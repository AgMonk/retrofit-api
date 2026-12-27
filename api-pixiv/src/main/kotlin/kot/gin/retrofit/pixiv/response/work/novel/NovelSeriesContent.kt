package kot.gin.retrofit.pixiv.response.work.novel

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.pixiv.response.bookmark.BookmarkData
import kot.gin.retrofit.pixiv.response.enums.AiType
import kot.gin.retrofit.pixiv.response.enums.Restrict
import kot.gin.retrofit.pixiv.response.enums.XRestrict

/**
 * @author BX-Gin
 * @since 2025/2/10 15:09
 */
class NovelSeriesContent {
    var aiType = AiType.RAW
    var bookmarkCount = 0
    var bookmarkData: BookmarkData? = null
    var characterCount = 0
    var commentHtml = ""
    var id = 0

    @set:JsonAlias("isBookmarkable")
    var bookmarkable = false

    @set:JsonAlias("isOriginal")
    var original = false
    var readingTime = 0
    var restrict = Restrict.PUBLIC
    var reuploadTimestamp by Zdt()
    var series = Series()
    var tags = listOf<String>()
    var textLength = 0
    var title = ""
    var uploadTimestamp by Zdt()
    var url = ""
    var useWordCount = false
    var userId = 0
    var wordCount = 0
    var xRestrict = XRestrict.SAFE

    companion object {
        class Series {
            var contentOrder: Int = 0
            var id: Int = 0
            var viewableType: Int = 0
        }
    }
}

