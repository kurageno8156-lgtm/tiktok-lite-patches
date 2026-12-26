package app.kurageno8156lgtm.patches.tiktoklite.navigation

import app.kurageno8156lgtm.patches.tiktoklite.shared.TikTokLiteConstants.COMPATIBILITY_TIKTOK_LITE_GO
import app.kurageno8156lgtm.patches.tiktoklite.shared.returnBooleanIfCompatible
import app.morphe.patcher.patch.booleanOption
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val removeNavigationTabsPatch = bytecodePatch(
    name = "Remove Navigation Tabs",
    description = "ナビゲーションバーやフィード上の不要なタブ・ボタン (Community / Create / Inbox / Friends / Shop / Search) を非表示にします。",
    default = false,
) {
    compatibleWith(COMPATIBILITY_TIKTOK_LITE_GO)

    val hideCommunityTab by booleanOption(
        key = "hideCommunityTab",
        default = false,
        title = "Hide Community Tab",
        description = "Community タブを非表示にします。",
    )

    val hideCreateButton by booleanOption(
        key = "hideCreateButton",
        default = false,
        title = "Hide Create / Publish Button",
        description = "下部ナビゲーションバーの作成 (+) ボタンを非表示にします。",
    )

    val hideInboxTab by booleanOption(
        key = "hideInboxTab",
        default = false,
        title = "Hide Inbox Tab",
        description = "Inbox (受信箱) タブを非表示にします。",
    )

    val hideFriendsTab by booleanOption(
        key = "hideFriendsTab",
        default = false,
        title = "Hide Friends Tab",
        description = "Friends (友達) タブを非表示にします。",
    )

    val hideShopTab by booleanOption(
        key = "hideShopTab",
        default = true,
        title = "Hide Shop Navigation Tab",
        description = "Shop (ショップ) タブを非表示にします。",
    )

    val hideSearchBar by booleanOption(
        key = "hideSearchBar",
        default = false,
        title = "Hide Feed Search Bar",
        description = "フィード上の検索バー/ピルを非表示にします。",
    )

    execute {
        val targets = listOf(
            hideCommunityTab to CommunityTabVisibilityFingerprint,
            hideCreateButton to CreateButtonVisibilityFingerprint,
            hideInboxTab to InboxTabVisibilityFingerprint,
            hideFriendsTab to FriendsTabVisibilityFingerprint,
            hideShopTab to ShopTabVisibilityFingerprint,
            hideSearchBar to SearchBarVisibilityFingerprint,
        )

        targets.forEach { (enabled, fingerprint) ->
            if (enabled == true) {
                runCatching {
                    fingerprint.method.returnBooleanIfCompatible(false)
                }
            }
        }
    }
}
