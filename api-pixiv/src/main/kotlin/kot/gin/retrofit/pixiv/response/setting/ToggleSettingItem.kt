package kot.gin.retrofit.pixiv.response.setting

import kot.gin.retrofit.pixiv.UnknownField

/**
 * @author BX-Gin
 * @since 2025/2/10 16:26
 */
class ToggleSettingItem {
    var disabled: Boolean? = null
    var label: String? = null
    var settingKey: String? = null
    var settingType: String? = null
    var type = ""
    var value: Int? = null
    var help: UnknownField = null
}