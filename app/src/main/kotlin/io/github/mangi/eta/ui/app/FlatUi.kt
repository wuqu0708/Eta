package io.github.mangi.eta.ui.app

/**
 * 全局扁平开关（二改）。
 *
 * 置为 true 后整条玻璃/模糊链路在编译期短路，视觉与性能同时收敛到「实色 + 描边」：
 *
 * - `rememberGlassBackdrop` / `captureGlassBackdrop` 不再申请离屏纹理与折射采样；
 * - `TopBarBackdrop` 的渐进模糊退回纯色刷子；
 * - `DemandSceneBackdrop.isActive` 恒为 false，所有弹层不再启用 progressiveBlur。
 *
 * 这样做直接省掉 `RuntimeShader` 采样和 `CompositingStrategy.Offscreen` 两层全屏重绘，
 * 滚动与页面转场时的 GPU 占用、内存带宽都会明显下降。
 *
 * 注意：这是编译期常量，改回 false 可一键恢复上游米 UI 质感，无需改动调用点。
 */
internal const val FLAT_UI: Boolean = true
