package kot.gin.retrofit.pixiv.response.work.novel

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.work.ContestData
import kot.gin.retrofit.pixiv.response.work.illust.SeriesNavData

/**
 * 小说详情
 * @author Gin
 * @since 2025/2/10 01:02
 * @property bookmarkCount 收藏数
 * @property commentCount 评论数
 * @property markerCount 标记数
 * @property likeCount 点赞数
 * @property pageCount 页数
 * @property viewCount 浏览数
 * @property characterCount 字数
 * @property coverUrl 封面
 * @property likeData 是否点赞
 * @property commentOff 评论是否关闭
 * @property hasGlossary
 * @property seriesNavData 系列导航数据
 * @property language 小说的写作语言
 * @property userNovels 作者其他小说
 * @property contestData 比赛活动数据
 */
class NovelDetail : NovelThumbnail() {
    var commentCount = 0
    var markerCount = 0
    var likeCount = 0
    var pageCount = 0
    var viewCount = 0
    var characterCount = 0
    var coverUrl = ""
    var likeData = false
    var commentOff = false
    var hasGlossary = false
    var seriesNavData: SeriesNavData? = null
    var userNovels: LinkedHashMap<Int, NovelThumbnail>? = null
    var contestData: List<ContestData>? = null
    var content = ""

    var uploadDate by Zdt()

    @set:JsonAlias("isLoginOnly")
    var loginOnly = false

    @set:JsonAlias("isBungei")
    var bungei = false

    var pollData: UnknownField = null
    var suggestedSettings: UnknownField = null
    var zoneConfig: UnknownField = null
    var descriptionBoothId: UnknownField = null
    var descriptionYoutubeId: UnknownField = null
    var comicPromotion: UnknownField = null
    var fanboxPromotion: UnknownField = null
    var contestBanners: UnknownField = null
    var request: UnknownField = null
    var imageResponseOutData: UnknownField = null
    var imageResponseData: UnknownField = null
    var imageResponseCount: UnknownField = null
    var textEmbeddedImages: UnknownField = null
    var extraData: UnknownField = null

    @set:JsonAlias("isCitableInCollection")
    var citableInCollection: UnknownField = null
}