package app.kurageno8156lgtm.patches.tiktoklite.login

import app.kurageno8156lgtm.patches.tiktoklite.shared.TikTokLiteConstants.COMPATIBILITY_TIKTOK_LITE_GO
import app.kurageno8156lgtm.patches.tiktoklite.shared.returnBooleanIfCompatible
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val disableLoginRequirementPatch = bytecodePatch(
    name = "Disable Login Requirement",
    description = "必須ログインウォールおよびログイン強制ゲートを無効化し、未ログイン状態での閲覧を可能にします。",
    default = true,
) {
    compatibleWith(COMPATIBILITY_TIKTOK_LITE_GO)

    execute {
        val candidates = listOf(
            MandatoryLoginGateFingerprint,
            ForceLoginGateFingerprint,
            NeedLoginWallFingerprint,
            LoginGuideDialogFingerprint,
        )

        var patchedCount = 0
        candidates.forEach { fingerprint ->
            runCatching {
                if (fingerprint.method.returnBooleanIfCompatible(false)) {
                    patchedCount++
                }
            }
        }

        check(patchedCount > 0) {
            "Disable Login Requirement could not match any login gate fingerprint in this TikTok Lite build. " +
                "Verify the APKMirror APKM for com.tiktok.lite.go 47.6.51 (470651)."
        }
    }
}
