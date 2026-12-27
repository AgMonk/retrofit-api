package kot.gin.retrofit.pixiv.response.profile

import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * 用户首页作品概况信息
 * - [ProfileBase] 中的字段包含快照信息
 * @author BX-Gin
 * @since 2025/2/12 11:55
 */
class ProfileTop : ProfileBase() {
    var requestPlans: UnknownField = null
    var requestPostWorks: RequestPostWorks? = null
    var collections: UnknownField = null
    var zoneConfig: UnknownField = null
    var extraData: UnknownField = null

    companion object {
        class RequestPostWorks {
            var artworks = listOf<IllustThumbnail>()
            var novels = listOf<NovelThumbnail>()
        }
    }
}