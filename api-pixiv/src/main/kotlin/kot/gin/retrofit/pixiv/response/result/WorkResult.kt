package kot.gin.retrofit.pixiv.response.result

import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.TagTranslation
import kot.gin.retrofit.pixiv.response.user.UserThumbnail
import kot.gin.retrofit.pixiv.response.work.Thumbnails
import kot.gin.retrofit.pixiv.response.work.illust.IllustSeries
import kot.gin.retrofit.pixiv.response.work.novel.NovelSeries

/**
 * 多种作品快照混合结果
 * @author Gin
 * @since 2025/2/9 14:15
 */
open class WorkResult {
    var tagTranslation: LinkedHashMap<String, TagTranslation>? = null
    var thumbnails = Thumbnails()
    var illustSeries = listOf<IllustSeries>()
    var novelSeries = listOf<NovelSeries>()
    var requests: UnknownField = null
    var users = listOf<UserThumbnail>()
}