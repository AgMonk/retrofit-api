package kot.gin.retrofit.response.base

/**
 * 分页数据
 * @author hjg71
 * @since 2026/4/10 11:16
 */
open class PageData<T> {
    var total: Int = 0
    var list: List<T>? = null
}