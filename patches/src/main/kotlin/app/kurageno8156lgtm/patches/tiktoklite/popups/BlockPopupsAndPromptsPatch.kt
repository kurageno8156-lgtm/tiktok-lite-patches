package app.kurageno8156lgtm.patches.tiktoklite.popups

import app.kurageno8156lgtm.patches.tiktoklite.shared.TikTokLiteConstants.COMPATIBILITY_TIKTOK_LITE_GO
import app.kurageno8156lgtm.patches.tiktoklite.shared.returnBooleanIfCompatible
import app.morphe.patcher.patch.booleanOption
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val blockPopupsAndPromptsPatch = bytecodePatch(
    name = "Block Popups & Prompts",
    description = "プッシュ通知許可プロンプトや各種ポップアップ・更新催促ダイアログの表示を抑制します。",
    default = true,
) {
    compatibleWith(COMPATIBILITY_TIKTOK_LITE_GO)

    val hideNotificationPrompts by booleanOption(
        key = "hideNotificationPrompts",
        default = true,
        title = "Hide Notification Prompts",
        description = "プッシュ通知許可プロンプト (POST_NOTIFICATIONS 誘導等) を抑制します。",
    )

    val suppressPromoPopups by booleanOption(
        key = "suppressPromoPopups",
        default = true,
        title = "Suppress Promo & Update Prompts",
        description = "PopLayer プロンプトおよび更新催促ダイアログを抑制します。",
    )

    execute {
        val notificationTargets = listOf(
            NotificationPermissionPromptFingerprint,
            NotificationGuideDialogFingerprint,
        )
        val promoTargets = listOf(
            PopLayerPromptFingerprint,
            UpdatePromptDialogFingerprint,
        )

        if (hideNotificationPrompts == true) {
            notificationTargets.forEach { fingerprint ->
                runCatching {
                    fingerprint.method.returnBooleanIfCompatible(false)
                }
            }
        }

        if (suppressPromoPopups == true) {
            promoTargets.forEach { fingerprint ->
                runCatching {
                    fingerprint.method.returnBooleanIfCompatible(false)
                }
            }
        }
    }
}
