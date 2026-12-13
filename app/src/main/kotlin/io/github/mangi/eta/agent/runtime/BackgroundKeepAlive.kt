package io.github.mangi.eta.agent.runtime

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import io.github.mangi.eta.core.AndroidAgentLogger

/**
 * 后台保活（二改，面向 LineageOS 等 AOSP 系 ROM）。
 *
 * 熄屏后 Eta 要继续跑 Agent 任务，必须跨过两道系统限制：
 *
 * 1. **Doze / App Standby 冻结**：熄屏一段时间后系统会冻结进程、掐断网络与定时器。
 *    唯一合规解法是把应用加进电池优化白名单（[PowerManager.isIgnoringBatteryOptimizations]）。
 * 2. **CPU 休眠**：屏幕关闭后 CPU 进入低功耗态，异步任务推进变慢。
 *    运行期持一个 [WakeLock] 可让 CPU 保持唤醒，任务结束后立刻释放。
 *
 * 这里两条都封好了：白名单走系统授权弹窗，WakeLock 按引用计数成对申请释放。
 */
internal object BackgroundKeepAlive {

    private const val WAKE_LOCK_TAG = "eta:agent-keep-alive"

    /** 当前是否已在电池优化白名单里（= 熄屏后不会被冻结）。 */
    fun isBatteryOptimizationIgnored(context: Context): Boolean {
        val power = context.getSystemService(PowerManager::class.java) ?: return false
        return power.isIgnoringBatteryOptimizations(context.packageName)
    }

    /**
     * 弹出系统「忽略电池优化」授权对话框。
     *
     * 部分 ROM（含部分 LOS 定制构建）没有实现该 Action，会抛 ActivityNotFoundException，
     * 此时回落到电池优化总列表页，用户可手动找到 Eta 关闭优化。
     */
    fun requestIgnoreBatteryOptimizations(context: Context): Boolean {
        val pkgUri = Uri.parse("package:${context.packageName}")
        val direct = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, pkgUri)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return runCatching {
            context.startActivity(direct)
            true
        }.getOrElse {
            AndroidAgentLogger.info("battery optimize direct action unavailable, fallback to list")
            val fallback = Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            runCatching { context.startActivity(fallback) }.isSuccess
        }
    }

    /** 申请一个让 CPU 保持唤醒的 WakeLock；失败返回 null。 */
    fun acquireCpuWakeLock(context: Context, timeoutMs: Long = 30 * 60 * 1000L): PowerManager.WakeLock? {
        val power = context.getSystemService(PowerManager::class.java) ?: return null
        return runCatching {
            power.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, WAKE_LOCK_TAG).apply {
                setReferenceCounted(false)
                acquire(timeoutMs)
            }
        }.getOrNull()?.takeIf { it.isHeld }
    }

    /** 释放 WakeLock；重复释放是安全的。 */
    fun releaseCpuWakeLock(lock: PowerManager.WakeLock?) {
        if (lock == null) return
        runCatching { if (lock.isHeld) lock.release() }
    }

    /** 白名单状态的可读描述，用于设置页摘要。 */
    fun describe(context: Context): String = when {
        isBatteryOptimizationIgnored(context) -> "已加入电池优化白名单，熄屏后不会被冻结"
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.M -> "未加入白名单，熄屏后系统可能冻结后台任务"
        else -> "系统版本过低，无法申请白名单"
    }
}