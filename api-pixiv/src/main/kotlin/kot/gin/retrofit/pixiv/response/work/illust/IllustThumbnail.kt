package kot.gin.retrofit.pixiv.response.work.illust

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.parameter.IllustType
import kot.gin.retrofit.pixiv.response.work.work.WorkThumbnail

/**
 * 绘画作品快照信息
 * @author BX-Gin
 * @since 2025/2/5 17:23
 * @property width 宽，第一张图
 * @property height 高，第一张图
 * @property pageCount 图片数量
 * @property alt 页面标题
 * @property seriesId 系列ID
 * @property seriesTitle 系列标题
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
open class IllustThumbnail : WorkThumbnail() {
    var width = 0
    var height = 0
    var pageCount = 0
    var alt = ""
    var illustType: IllustType? = null
    var sl: UnknownField = null
    var urls: IllustUrls? = null

    var seriesId: Int? = null
    var seriesTitle: String? = null

    @set:JsonAlias("isOriginal")
    var isOriginal: UnknownField = null
    var type: UnknownField = null

    @set:JsonAlias("isHowto","is_howto")
    var isHowto = false
    var genre: UnknownField = null
    var textCount: UnknownField = null
    var wordCount: UnknownField = null
    var deletable: UnknownField = null
    var readingTime: UnknownField = null
    var draggable: UnknownField = null
    var useWordCount: UnknownField = null
    var contentUrl: UnknownField = null
    open var bookmarkCount = 0
    var marker: UnknownField = null
    var seriesContentOrder: UnknownField = null
    var language: UnknownField = null
}