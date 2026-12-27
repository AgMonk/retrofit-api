package kot.gin.retrofit.pixiv.response.work

import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * @author Gin
 * @date 2025/02/09 00:51
 */
class Thumbnails {
    var illust = listOf<IllustThumbnail>()
    var novel = listOf<NovelThumbnail>()
    var novelSeries: UnknownField = null
    var novelDraft: UnknownField = null
    var collection: UnknownField = null
}