package kot.gin.retrofit.iwara.response

/**
 * 分页数据
 * @author BX-Gin
 * @since 2025/2/18 09:57
 */
class PageData<T> {
    var count = 0
    var limit = 0
    var page = 0
    var results = listOf<T>()
    var pendingCount: Int? = null
    var type: String? = null

    val maxPage
        get() = if (count == 0) 0 else (count - 1) / limit
}