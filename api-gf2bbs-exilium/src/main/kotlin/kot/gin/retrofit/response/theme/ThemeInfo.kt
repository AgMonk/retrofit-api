package kot.gin.retrofit.response.theme

/**
 * 话题信息-简单
 * @author Gin
 * @since 2026/4/11 17:21
 * @property active 是否活动话题
 * @property sort 排序
 *
 * */

class ThemeInfo {
    var id: Int = 0
    var name: String = ""
    var sort: Int = 0
    var active: Boolean = false


    class P{
        var themeList: List<ThemeInfo> = listOf()
        var totalCount: Int? = null
    }
}