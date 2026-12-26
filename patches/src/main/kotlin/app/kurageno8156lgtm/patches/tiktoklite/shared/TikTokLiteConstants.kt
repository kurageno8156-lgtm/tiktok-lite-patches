package app.kurageno8156lgtm.patches.tiktoklite.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi

object TikTokLiteConstants {
    const val PACKAGE_NAME = "com.tiktok.lite.go"
    const val TARGET_VERSION = "47.6.51"
    const val TARGET_VERSION_CODE = 470651

    /**
     * Pinned to TikTok Lite 47.6.51 (470651) APKMirror APKM bundle.
     * APKPure XAPK builds and other builds with the same version string may fail fingerprinting.
     */
    val COMPATIBILITY_TIKTOK_LITE_GO = Compatibility(
        name = "TikTok Lite",
        packageName = PACKAGE_NAME,
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x000000,
        targets = listOf(
            AppTarget(
                version = TARGET_VERSION,
                versionCodes = mapOf(
                    SupportedAbi.ARM64_V8A to TARGET_VERSION_CODE,
                    SupportedAbi.ARMEABI_V7A to TARGET_VERSION_CODE,
                ),
                description = "APKMirror APKM bundle (arm64-v8a + armeabi-v7a, 120-640dpi). Do not use APKPure XAPK.",
            ),
        ),
    )
}
