package kot.gin.retrofit.parameter.base

/**
 * 公共分页参数
 * @author Gin
 * @since 2026/4/11 17:08
 */

open class PageParam(
    val pageNum: Int = 1,
    val pageSize: Int = 20,
)