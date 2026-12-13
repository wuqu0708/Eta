package io.github.mangi.eta.agent.overlay

import android.content.Context
import android.graphics.PixelFormat
import android.os.SystemClock
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.mangi.eta.agent.virtualdisplay.VirtualDisplaySnapshot
import kotlin.math.hypot
import kotlin.math.roundToInt
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 虚拟屏预览独立浮窗（二改）。
 *
 * 上游把画面固定在扩展胶囊面板内部（`VirtualDisplayStageSection` 用 `fillMaxWidth` +
 * 固定 [StageCanvasHeight] 锁死在面板里），用户既不能把它拖到别处，也不能改大小。
 *
 * 这里拆成一块独立的 [WindowManager] 浮窗：
 * - 顶部拖拽条：按住可把整个预览拖到屏幕任意位置（带安全区钳位）；
 * - 右下角缩放手柄：拖动改变窗口宽高，内部画面按比例自适应留白，不拉伸变形；
 * - 双击拖拽条：在「记忆尺寸」与「贴边全屏」之间切换；
 * - 位置与尺寸写入 SharedPreferences，下次运行沿用。
 *
 * 画面区域本身不拦截拖拽手势，触摸仍按归一化坐标注入虚拟屏，保持手动接管可用。
 */
internal class VirtualDisplayStageWindow(
    private val context: Context,
    private val windowManager: WindowManager,
    private val windowType: Int,
    private val createComposeView: (content: @Composable () -> Unit) -> ComposeView,
    private val onTapCanvas: (Float, Float, Boolean) -> Unit,
    private val onSwipeCanvas: (Float, Float, Float, Float, Int) -> Unit,
) {

    private var view: ComposeView? = null
    private var params: WindowManager.LayoutParams? = null
    private val snapshotState = mutableStateOf(VirtualDisplaySnapshot.Inactive)

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /** 当前是否处于「贴边全屏」状态，仅用于双击切换判断。 */
    private var fullscreen = false

    /** 当前停靠边：0=未停靠，1=左，2=右。停靠时窗口收成细竖条，不挡视线。 */
    private var dockedEdge: Int = EDGE_NONE

    private fun density() = context.resources.displayMetrics.density

    private fun dpToPx(dp: Int): Int = (dp * density()).roundToInt()

    private fun screenSize(): Pair<Int, Int> {
        val dm = context.resources.displayMetrics
        return dm.widthPixels to dm.heightPixels
    }

    fun update(snapshot: VirtualDisplaySnapshot) {
        snapshotState.value = snapshot
        if (!snapshot.active) {
            hide()
            return
        }
        if (view == null) show()
    }

    private fun show() {
        val size = screenSize()
        val savedW = prefs.getInt(KEY_WIDTH, dpToPx(DEFAULT_WIDTH_DP)).coerceAtLeast(dpToPx(MIN_WIDTH_DP))
        val savedH = prefs.getInt(KEY_HEIGHT, dpToPx(DEFAULT_HEIGHT_DP)).coerceAtLeast(dpToPx(MIN_HEIGHT_DP))
        val savedX = prefs.getInt(KEY_X, ((size.first - savedW) / 2f).roundToInt())
        val savedY = prefs.getInt(KEY_Y, dpToPx(DEFAULT_Y_DP))

        val composeView = createComposeView {
            VirtualDisplayStageFloatContent(
                snapshot = snapshotState.value,
                accent = MiuixTheme.colorScheme.primary,
                dockedEdge = dockedEdge,
                onDragBy = ::moveBy,
                onDragSettled = ::onDragSettled,
                onResizeBy = ::resizeBy,
                onToggleFullscreen = ::toggleFullscreen,
                onClose = ::hide,
                onUndock = ::undock,
                onReset = ::resetToDefault,
                onTapCanvas = onTapCanvas,
                onSwipeCanvas = onSwipeCanvas,
            )
        }
        val lp = WindowManager.LayoutParams(
            savedW,
            savedH,
            windowType,
            WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED or
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT,
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = savedX.coerceIn(0, (size.first - savedW).coerceAtLeast(0))
            y = savedY.coerceIn(0, (size.second - savedH).coerceAtLeast(0))
        }
        runCatching { windowManager.addView(composeView, lp) }.onFailure { return }
        view = composeView
        params = lp
        fullscreen = false
    }

    fun hide() {
        val v = view ?: return
        runCatching { windowManager.removeViewImmediate(v) }
        view = null
        params = null
    }

    private fun persist() {
        val lp = params ?: return
        prefs.edit()
            .putInt(KEY_X, lp.x)
            .putInt(KEY_Y, lp.y)
            .putInt(KEY_WIDTH, lp.width)
            .putInt(KEY_HEIGHT, lp.height)
            .apply()
    }

    /** 拖拽移动：按安全区钳位，避免整块跑到状态栏挖孔或手势条后面。 */
    private fun moveBy(dxPx: Float, dyPx: Float) {
        val lp = params ?: return
        val (sw, sh) = screenSize()
        lp.x = (lp.x + dxPx.roundToInt()).coerceIn(0, (sw - lp.width).coerceAtLeast(0))
        lp.y = (lp.y + dyPx.roundToInt()).coerceIn(0, (sh - lp.height).coerceAtLeast(0))
        runCatching { windowManager.updateViewLayout(view ?: return, lp) }
        persist()
    }

    /**
     * 拖拽结束：若窗口已越过左右边缘阈值，自动收成贴边细竖条（二改）。
     *
     * 细条状态下画面不再渲染整帧，只留一个可点按的耳朵，
     * 点一下即可弹回展开尺寸，避免长期遮挡主屏内容。
     */
    private fun onDragSettled() {
        val lp = params ?: return
        if (dockedEdge != EDGE_NONE) return
        val (sw, _) = screenSize()
        val trigger = dpToPx(DOCK_TRIGGER_DP)
        val nearLeft = lp.x <= trigger
        val nearRight = lp.x + lp.width >= sw - trigger
        if (!nearLeft && !nearRight) return

        // 记住展开态几何，便于点按耳朵时还原
        prefs.edit()
            .putInt(KEY_EXPAND_X, lp.x)
            .putInt(KEY_EXPAND_Y, lp.y)
            .putInt(KEY_EXPAND_WIDTH, lp.width)
            .putInt(KEY_EXPAND_HEIGHT, lp.height)
            .apply()

        dockedEdge = if (nearLeft) EDGE_LEFT else EDGE_RIGHT
        lp.width = dpToPx(DOCK_WIDTH_DP)
        lp.height = dpToPx(DOCK_HEIGHT_DP)
        lp.x = if (nearLeft) 0 else (sw - lp.width).coerceAtLeast(0)
        runCatching { windowManager.updateViewLayout(view ?: return, lp) }
    }

    /** 点按贴边耳朵：从细条弹回展开尺寸。 */
    private fun undock() {
        val lp = params ?: return
        if (dockedEdge == EDGE_NONE) return
        dockedEdge = EDGE_NONE
        lp.x = prefs.getInt(KEY_EXPAND_X, lp.x)
        lp.y = prefs.getInt(KEY_EXPAND_Y, lp.y)
        lp.width = prefs.getInt(KEY_EXPAND_WIDTH, dpToPx(DEFAULT_WIDTH_DP))
        lp.height = prefs.getInt(KEY_EXPAND_HEIGHT, dpToPx(DEFAULT_HEIGHT_DP))
        runCatching { windowManager.updateViewLayout(view ?: return, lp) }
    }

    /** 长按：复位到默认位置与尺寸（二改）。 */
    private fun resetToDefault() {
        val lp = params ?: return
        val (sw, sh) = screenSize()
        dockedEdge = EDGE_NONE
        fullscreen = false
        lp.width = dpToPx(DEFAULT_WIDTH_DP)
        lp.height = dpToPx(DEFAULT_HEIGHT_DP)
        lp.x = ((sw - lp.width) / 2f).roundToInt().coerceAtLeast(0)
        lp.y = dpToPx(DEFAULT_Y_DP).coerceIn(0, (sh - lp.height).coerceAtLeast(0))
        runCatching { windowManager.updateViewLayout(view ?: return, lp) }
        persist()
    }

    /** 右下角缩放：宽高独立调整，画面按比例留白，不会拉伸变形。 */
    private fun resizeBy(dxPx: Float, dyPx: Float) {
        val lp = params ?: return
        val (sw, sh) = screenSize()
        lp.width = (lp.width + dxPx.roundToInt())
            .coerceIn(dpToPx(MIN_WIDTH_DP), (sw - lp.x).coerceAtLeast(dpToPx(MIN_WIDTH_DP)))
        lp.height = (lp.height + dyPx.roundToInt())
            .coerceIn(dpToPx(MIN_HEIGHT_DP), (sh - lp.y).coerceAtLeast(dpToPx(MIN_HEIGHT_DP)))
        runCatching { windowManager.updateViewLayout(view ?: return, lp) }
        persist()
    }

    /** 双击拖拽条：在记忆尺寸与贴边全屏之间切换。 */
    private fun toggleFullscreen() {
        val lp = params ?: return
        val (sw, sh) = screenSize()
        if (!fullscreen) {
            prefs.edit()
                .putInt(KEY_RESTORE_X, lp.x)
                .putInt(KEY_RESTORE_Y, lp.y)
                .putInt(KEY_RESTORE_WIDTH, lp.width)
                .putInt(KEY_RESTORE_HEIGHT, lp.height)
                .apply()
            lp.x = 0
            lp.y = 0
            lp.width = sw
            lp.height = sh
            fullscreen = true
        } else {
            lp.x = prefs.getInt(KEY_RESTORE_X, dpToPx(DEFAULT_X_DP))
            lp.y = prefs.getInt(KEY_RESTORE_Y, dpToPx(DEFAULT_Y_DP))
            lp.width = prefs.getInt(KEY_RESTORE_WIDTH, dpToPx(DEFAULT_WIDTH_DP))
            lp.height = prefs.getInt(KEY_RESTORE_HEIGHT, dpToPx(DEFAULT_HEIGHT_DP))
            fullscreen = false
            persist()
        }
        runCatching { windowManager.updateViewLayout(view ?: return, lp) }
    }

    private companion object {
        const val PREFS_NAME = "eta_virtual_stage_window"
        const val KEY_X = "x"
        const val KEY_Y = "y"
        const val KEY_WIDTH = "width"
        const val KEY_HEIGHT = "height"
        const val KEY_RESTORE_X = "restore_x"
        const val KEY_RESTORE_Y = "restore_y"
        const val KEY_RESTORE_WIDTH = "restore_width"
        const val KEY_RESTORE_HEIGHT = "restore_height"
        const val DEFAULT_WIDTH_DP = 236
        const val DEFAULT_HEIGHT_DP = 460
        const val DEFAULT_Y_DP = 120
        const val DEFAULT_X_DP = 24
        const val MIN_WIDTH_DP = 140
        const val MIN_HEIGHT_DP = 240
        const val DOCK_TRIGGER_DP = 28
        const val DOCK_WIDTH_DP = 20
        const val DOCK_HEIGHT_DP = 58
        const val EDGE_NONE = 0
        const val EDGE_LEFT = 1
        const val EDGE_RIGHT = 2
        const val KEY_EXPAND_X = "expand_x"
        const val KEY_EXPAND_Y = "expand_y"
        const val KEY_EXPAND_WIDTH = "expand_width"
        const val KEY_EXPAND_HEIGHT = "expand_height"
    }
}

/**
 * 浮窗内画面的手势识别：区分点击 / 长按 / 滑动，坐标归一化后交给虚拟屏注入。
 *
 * 与胶囊面板里的 `VirtualDisplayStageSection` 保持同一套判定口径，
 * 唯一差别是不在这里触发接管——浮窗只负责把原始触摸喂给虚拟屏。
 */
private suspend fun PointerInputScope.awaitPointerGestureLoop(
    touchSlop: Float,
    longPressTimeoutMs: Long,
    onTap: (Float, Float, Boolean) -> Unit,
    onSwipe: (Float, Float, Float, Float, Int) -> Unit,
) {
    awaitEachGesture {
        val down = awaitFirstDown(requireUnconsumed = false)
        down.consume()
        val startPos = down.position
        val downAt = SystemClock.uptimeMillis()
        var lastPos = startPos
        var dragged = false

        do {
            val event = awaitPointerEvent()
            val change = event.changes.firstOrNull { it.id == down.id } ?: event.changes.firstOrNull()
            if (change != null) {
                lastPos = change.position
                if (hypot(lastPos.x - startPos.x, lastPos.y - startPos.y) > touchSlop) {
                    dragged = true
                }
                change.consume()
            }
        } while (event.changes.any { it.pressed })

        val w = size.width.toFloat().coerceAtLeast(1f)
        val h = size.height.toFloat().coerceAtLeast(1f)
        val elapsed = (SystemClock.uptimeMillis() - downAt).toInt()
        if (dragged) {
            onSwipe(
                (startPos.x / w).coerceIn(0f, 1f),
                (startPos.y / h).coerceIn(0f, 1f),
                (lastPos.x / w).coerceIn(0f, 1f),
                (lastPos.y / h).coerceIn(0f, 1f),
                elapsed.coerceIn(180, 900),
            )
        } else {
            onTap(
                (lastPos.x / w).coerceIn(0f, 1f),
                (lastPos.y / h).coerceIn(0f, 1f),
                elapsed >= longPressTimeoutMs,
            )
        }
    }
}

/**
 * 浮窗内容：拖拽条 + 画面 + 缩放手柄。
 *
 * 画面区域刻意不消费拖拽手势——触摸要按归一化坐标注入虚拟屏，
 * 拖动与缩放只发生在顶部条和右下角手柄上，避免与「手动接管」抢事件。
 */
@Composable
private fun VirtualDisplayStageFloatContent(
    snapshot: VirtualDisplaySnapshot,
    accent: Color,
    dockedEdge: Int,
    onDragBy: (Float, Float) -> Unit,
    onDragSettled: () -> Unit,
    onResizeBy: (Float, Float) -> Unit,
    onToggleFullscreen: () -> Unit,
    onClose: () -> Unit,
    onUndock: () -> Unit,
    onReset: () -> Unit,
    onTapCanvas: (Float, Float, Boolean) -> Unit,
    onSwipeCanvas: (Float, Float, Float, Float, Int) -> Unit,
) {
    // 贴边细条态：只画一个可点按的耳朵，不渲染画面，避免遮挡主屏。
    if (dockedEdge != 0) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(10.dp))
                .background(accent.copy(alpha = 0.85f))
                .pointerInput(Unit) { detectTapGestures { onUndock() } },
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(22.dp)
                    .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(2.dp)),
            )
        }
        return
    }

    var resizeArmed by remember { mutableStateOf(false) }
    val shape = RoundedCornerShape(18.dp)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(shape)
            .background(MiuixTheme.colorScheme.surface)
            .border(0.75.dp, accent.copy(alpha = 0.32f), shape),
    ) {
        Column(Modifier.fillMaxSize()) {
            // ── 拖拽条：按住移动窗口，双击切换全屏 ─────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(26.dp)
                    .background(MiuixTheme.colorScheme.surfaceContainerHigh)
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onDoubleTap = { onToggleFullscreen() },
                            onLongPress = { onReset() },
                        )
                    }
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = { onDragSettled() },
                            onDragCancel = { onDragSettled() },
                        ) { change, dragAmount ->
                            change.consume()
                            onDragBy(dragAmount.x, dragAmount.y)
                        }
                    },
                contentAlignment = Alignment.CenterStart,
            ) {
                Box(
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .width(34.dp)
                        .height(4.dp)
                        .background(accent.copy(alpha = 0.45f), RoundedCornerShape(2.dp)),
                )
                Text(
                    text = snapshot.appName.ifBlank { "虚拟屏" },
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary.copy(alpha = 0.72f),
                    fontSize = 10.sp,
                    modifier = Modifier.padding(start = 54.dp),
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 8.dp)
                        .size(18.dp)
                        .clip(RoundedCornerShape(9.dp))
                        .background(MiuixTheme.colorScheme.surfaceVariant)
                        .pointerInput(Unit) { detectTapGestures { onClose() } },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "×",
                        color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                        fontSize = 11.sp,
                    )
                }
            }

            // ── 画面：触摸按归一化坐标注入虚拟屏 ─────────────────────────────
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .pointerInput(snapshot.displayId, snapshot.userControlling) {
                        awaitPointerGestureLoop(
                            touchSlop = viewConfiguration.touchSlop.toFloat(),
                            longPressTimeoutMs = viewConfiguration.longPressTimeoutMillis,
                            onTap = onTapCanvas,
                            onSwipe = onSwipeCanvas,
                        )
                    },
                contentAlignment = Alignment.Center,
            ) {
                val frame = snapshot.frame
                if (frame != null) {
                    Image(
                        bitmap = frame,
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Text(
                        text = snapshot.appName.ifBlank { "虚拟屏" },
                        color = MiuixTheme.colorScheme.onSurfaceVariantSummary.copy(alpha = 0.6f),
                        fontSize = 12.sp,
                    )
                }
            }
        }

        // ── 缩放手柄：右下角，拖动改变窗口尺寸 ────────────────────────────
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(28.dp)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { resizeArmed = true },
                        onDragEnd = { resizeArmed = false },
                        onDragCancel = { resizeArmed = false },
                    ) { change, dragAmount ->
                        change.consume()
                        onResizeBy(dragAmount.x, dragAmount.y)
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .graphicsLayer { alpha = if (resizeArmed) 1f else 0.55f }
                    .background(accent.copy(alpha = 0.5f), RoundedCornerShape(3.dp)),
            )
        }
    }
}
