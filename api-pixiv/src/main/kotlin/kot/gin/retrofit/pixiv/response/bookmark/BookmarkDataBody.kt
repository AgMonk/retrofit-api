package kot.gin.retrofit.pixiv.response.bookmark

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * @author bx002
 * @since 2024/2/18 15:43
 */
class BookmarkDataBody {
    var bookmarkData: BookmarkData? = null
    var id: Long? = null

    @JsonAlias("isBookmarkable")
    var bookmarkAble: Boolean? = null
}