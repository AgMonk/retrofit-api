package kot.gin.retrofit.pixiv.response.recommend

import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * 通用推荐作品响应体
 * @author BX-Gin
 * @since 2025/2/7 09:25
 */
open class RecommendBody {
    var illusts: List<IllustThumbnail>? = null
    var novels: List<NovelThumbnail>? = null
}