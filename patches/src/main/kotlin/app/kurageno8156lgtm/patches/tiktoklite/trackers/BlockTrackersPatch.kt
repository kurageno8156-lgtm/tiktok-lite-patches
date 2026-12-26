package app.kurageno8156lgtm.patches.tiktoklite.trackers

import app.kurageno8156lgtm.patches.tiktoklite.shared.TikTokLiteConstants.COMPATIBILITY_TIKTOK_LITE_GO
import app.kurageno8156lgtm.patches.tiktoklite.shared.returnVoidIfCompatible
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val blockTrackersPatch = bytecodePatch(
    name = "Block Trackers",
    description = "ByteDance AppLog のテレメトリ送信 (onEventV3) および Npth クラッシュレポートを無効化します。",
    default = true,
) {
    compatibleWith(COMPATIBILITY_TIKTOK_LITE_GO)

    execute {
        // Strict match on primary AppLog.onEventV3 target to verify APK compatibility.
        val primaryOnEventV3 = AppLogOnEventV3Fingerprint.method
        primaryOnEventV3.returnVoidIfCompatible()

        // Also neutralize any remaining overloads of AppLog.onEventV3 in the same class.
        AppLogOnEventV3Fingerprint.classDef.methods
            .filter { it.name == "onEventV3" && it.returnType == "V" }
            .forEach { method ->
                method.returnVoidIfCompatible()
            }

        // Neutralize Npth crash reporting overloads when present in this build.
        runCatching {
            NpthInitFingerprint.classDef.methods
                .filter { it.name == "init" && it.returnType == "V" }
                .forEach { method ->
                    method.returnVoidIfCompatible()
                }
        }
    }
}
