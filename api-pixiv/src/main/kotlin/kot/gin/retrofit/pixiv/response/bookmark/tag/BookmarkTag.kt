package kot.gin.retrofit.pixiv.response.bookmark.tag

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 收藏的标签
 * @author BX-Gin
 * @since 2024/2/29 14:39
 */
class BookmarkTag {
    @set:JsonAlias("cnt")
    var count: Int? = null
    var tag: String? = null
}