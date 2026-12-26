package app.kurageno8156lgtm.patches.tiktoklite.trackers

import app.morphe.patcher.Fingerprint

/**
 * Primary ByteDance AppLog event entry point (non-obfuscated public API).
 * Note: Only APKMirror APKM builds of TikTok Lite 47.6.51 (470651) are guaranteed to match.
 */
object AppLogOnEventV3Fingerprint : Fingerprint(
    definingClass = "Lcom/bytedance/applog/AppLog;",
    name = "onEventV3",
    returnType = "V",
)

/**
 * ByteDance Npth crash reporter initialization hook (optional secondary target).
 */
object NpthInitFingerprint : Fingerprint(
    definingClass = "Lcom/bytedance/crash/Npth;",
    name = "init",
    returnType = "V",
)
