package kot.gin.retrofit.pixiv.response.setting

/**
 * 开关设置分组
 * @author BX-Gin
 * @since 2025/2/10 16:24
 */
class ToggleSettingGroup {
    var groupType = ""
    var items = listOf<ToggleSettingItem>()
    var label = ""
    var type = ""
}