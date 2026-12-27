package kot.gin.retrofit.pixiv.response.setting

import kot.gin.retrofit.pixiv.UnknownField

/**
 * 设置，未包含所有字段
 * @author BX-Gin
 * @since 2025/2/10 16:15
 * @property hideAiWorks 是否隐藏AI作品
 * @property mail 邮件通知选项
 * @property notifications 站内通知选项
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class PixivSettings {
    var hideAiWorks = false
    var mail: ToggleSettingGroup = ToggleSettingGroup()
    var notifications: ToggleSettingGroup = ToggleSettingGroup()
    var mailNotificationSuspended: UnknownField = null
    var mailAddressNotificationResumeLink: UnknownField = null
    var languages: UnknownField = null
    var ads: UnknownField = null
    var accountPortalLink: UnknownField = null
    var messageFlag: UnknownField = null
    var readingStatusOptout: UnknownField = null
    var location: UnknownField = null
    var noEmailAuthorized: UnknownField = null
    var optoutRenewal: UnknownField = null
    var zoneConfig: UnknownField = null
    var allowCitationUser: UnknownField = null
    var collectionCitedCount: UnknownField = null
}
