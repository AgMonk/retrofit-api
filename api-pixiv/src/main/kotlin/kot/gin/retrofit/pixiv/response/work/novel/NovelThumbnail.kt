package kot.gin.retrofit.pixiv.response.work.novel

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.parameter.NovelLanguage
import kot.gin.retrofit.pixiv.response.work.work.WorkThumbnail

/**
 * 小说快照信息
 * @author BX-Gin
 * @since 2025/2/5 17:55
 * @property readingTime 阅读耗时（秒）
 * @property textCount 字数(可能为字节数)
 * @property wordCount 字数
 * @property seriesId 小说系列ID
 * @property seriesTitle 小说系列标题
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
open class NovelThumbnail : WorkThumbnail() {
    var useWordCount = false
    var readingTime = 0
    var textCount = 0
    var wordCount = 0
    var bookmarkCount = 0
    var seriesContentOrder = 0
    var language: NovelLanguage? = null

    var seriesId: Int? = null
    var seriesTitle: String? = null
    var maskReason: String? = null

    var genre: UnknownField = null
    var marker: UnknownField = null
    var type: UnknownField = null
    var text: UnknownField = null
    var deletable: UnknownField = null
    var draggable: UnknownField = null
    var contentUrl: UnknownField = null

    @set:JsonAlias("isOriginal")
    var original = false
}