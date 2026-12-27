package kot.gin.retrofit.pixiv.response.bookmark.tag

/**
 * 用户的收藏标签信息
 * @author BX-Gin
 * @since 2024/2/29 14:39
 * @property private 不公开作品使用的收藏标签
 * @property public 公开作品使用的收藏标签
 * @property tooManyBookmark
 * @property tooManyBookmarkTags
 * @constructor
 */
class BookmarkTagBody {
    var private = listOf<BookmarkTag>()
    var public = listOf<BookmarkTag>()
    var tooManyBookmark = false
    var tooManyBookmarkTags = false
}