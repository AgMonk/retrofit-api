package kot.gin.retrofit.pixiv.response.profile

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.deserializer.PickupJsonDeserializer
import kot.gin.retrofit.pixiv.response.work.illust.IllustSeries
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelSeries
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail
import kot.gin.retrofit.pixiv.response.work.work.WorkThumbnail

/**
 * 用户的完整概况
 * - [ProfileBase] 中的字段只有ID没有快照信息
 * @author BX-Gin
 * @since 2025/2/12 10:19
 * @property shouldShowSensitiveNotice Boolean
 * @property externalSiteWorksStatus ProfileAll.Companion.ExternalSiteWorksStatus
 * @property mangaSeries 漫画系列
 * @property novelSeries 小说系列
 * @property request 根据请求创作的作品
 * @property pickup 精选作品, 实际类型为 [IllustThumbnail] 或 [NovelThumbnail]
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ProfileAll : ProfileBase() {
    @JsonDeserialize(using = PickupJsonDeserializer::class)
    var pickup = listOf<WorkThumbnail>()
    var shouldShowSensitiveNotice = false
    var request = Request()
    var externalSiteWorksStatus = ExternalSiteWorksStatus()
    var mangaSeries = listOf<IllustSeries>()
    var novelSeries = listOf<NovelSeries>()
    var collections: UnknownField = null
    var collectionIds: UnknownField = null
    var bookmarkCount: UnknownField = null

    companion object {
        class ExternalSiteWorksStatus {
            var booth = true
            var sketch = false
            var vroidHub = false
        }

        class Request {
            var showRequestSentTab = false
            var showRequestTab = false
            var postWorks = PostWorks()
        }

        class PostWorks {
            var artworks = listOf<Int>()
            var novels = listOf<Int>()
        }
    }
}