package kot.gin.retrofit.pixiv.response.bookmark

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/10/12 14:20
 */
data class BookmarkAddBody(
    /**
     * 收藏id 用于移除收藏
     */
    @set:JsonAlias("last_bookmark_id")
    var lastBookmarkId: Long? = null,

    @set:JsonAlias("stacc_status_id")
    var statusId: Long? = null,
)