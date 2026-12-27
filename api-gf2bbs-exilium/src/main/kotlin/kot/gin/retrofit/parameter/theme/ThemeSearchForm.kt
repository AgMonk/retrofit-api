package kot.gin.retrofit.parameter.theme

import kot.gin.retrofit.parameter.base.PageParam

/**
 * @author Gin
 * @since 2026/4/12 01:21
 */

class ThemeSearchForm(
    val keyWord:String = "",
    pageNum: Int = 1,
    pageSize: Int = 10
): PageParam(pageNum, pageSize)