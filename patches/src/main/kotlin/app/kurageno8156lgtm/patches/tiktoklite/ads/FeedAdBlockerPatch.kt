package app.kurageno8156lgtm.patches.tiktoklite.ads

import app.kurageno8156lgtm.patches.tiktoklite.shared.TikTokLiteConstants.COMPATIBILITY_TIKTOK_LITE_GO
import app.kurageno8156lgtm.patches.tiktoklite.shared.returnBooleanIfCompatible
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val feedAdBlockerPatch = bytecodePatch(
    name = "Hide Ads / Feed Ad Blocker",
    description = "フィード広告・商材広告・スプラッシュ広告の判定を無効化します。",
    default = true,
) {
    compatibleWith(COMPATIBILITY_TIKTOK_LITE_GO)

    execute {
        val candidates = listOf(
            FeedIsAdGateFingerprint,
            FeedCommerceAdFingerprint,
            FeedAdAwemeFingerprint,
            SplashAdGateFingerprint,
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
            "Hide Ads / Feed Ad Blocker could not match any ad gate fingerprint in this TikTok Lite build. " +
                "Verify the APKMirror APKM for com.tiktok.lite.go 47.6.51 (470651)."
        }
    }
}
