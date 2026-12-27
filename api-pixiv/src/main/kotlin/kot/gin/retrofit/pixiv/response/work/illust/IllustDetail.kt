package kot.gin.retrofit.pixiv.response.work.illust

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.response.FanRequest
import kot.gin.retrofit.pixiv.response.work.ContestData

/**
 * 绘画作品详情
 * @author BX-Gin
 * @since 2025/2/5 17:24
 * @property uploadDate 上传时间
 * @property illustId 绘画ID
 * @property illustTitle 绘画标题
 * @property illustComment 绘画描述
 * @property pageCount 包含图片数
 * @property bookmarkCount 收藏数
 * @property commentCount 评论数
 * @property viewCount 浏览数
 * @property bookmarkData 收藏数据
 * @property likeCount 点赞数
 * @property viewCount 浏览数
 * @property commentOff 评论是否关闭
 * @property likeData 是否已点赞
 * @property userAccount 用户账号
 * @property userIllusts 用户其他作品
 * @property seriesNavData 系列导航数据
 * @property request 关联约稿信息
 * @property contestData 比赛活动数据
 * @property allUrls 包含的所有图片原图地址
 */
class IllustDetail : IllustThumbnail() {
    var illustId = 0
    override var bookmarkCount = 0
    var commentCount = 0
    var likeCount = 0
    var viewCount = 0
    var commentOff = false
    var commissionLinkHidden = false
    var locationMask = false
    var likeData = false
    var illustComment = ""
    var illustTitle = ""
    var userAccount = ""
    var userIllusts: LinkedHashMap<Int, IllustThumbnail>? = null
    var seriesNavData: SeriesNavData? = null
    var request: FanRequest? = null
    var contestData: List<ContestData>? = null

    @set:JsonAlias("isLoginOnly")
    var loginOnly = false
    var uploadDate by Zdt()

    var reuploadDate by Zdt()


    /*以下为含义未名字段*/

    var bookStyle: UnknownField = null
    var descriptionBoothId: UnknownField = null
    var descriptionYoutubeId: UnknownField = null
    var comicPromotion: UnknownField = null
    var contestBanners: UnknownField = null
    var pollData: UnknownField = null
    var responseCount: UnknownField = null
    var fanboxPromotion: UnknownField = null
    var imageResponseCount: UnknownField = null
    var imageResponseData: UnknownField = null
    var imageResponseOutData: UnknownField = null
    var zoneConfig: UnknownField = null
    var extraData: UnknownField = null
    @set:JsonAlias("isCitableInCollection")
    var isCitableInCollection: UnknownField = null

    val allUrls: List<String>
        get() {
            val ori = urls?.original?.takeIf { it.isNotEmpty() } ?: return listOf()
            return IntRange(0, pageCount - 1).map { ori.replace("_p0", "_p$it") }
        }
}