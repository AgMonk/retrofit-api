package kot.gin.retrofit.pixiv.response.ranking

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonNaming
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.deserializer.RankingIllustSeriesJsonDeserializer
import kot.gin.retrofit.pixiv.parameter.IllustType
import response.ranking.RankingIllustSeries

/**
 * 上榜绘画信息
 * @author BX-Gin
 * @since 2025/2/10 10:18
 * @property attr String
 * @property bookmarkable 是否可收藏
 * @property date 上传日期时间，遵循东九区时间，以当前语言表示
 * @property width 宽
 * @property height 高
 * @property rank 当前排名
 * @property yesRank 昨日排名
 * @property illustContentType 绘画作品中出现的要素
 * @property title 标题
 * @property url 封面URL
 * @property tags 标签
 * @property illustId ID
 * @property userId 作者用户ID
 * @property ratingCount Int
 * @property illustPageCount 作品页面数
 * @property viewCount 浏览量
 * @property illustType 绘画类型
 * @property illustSeries UnknownField
 * @property isBookmarked 是否已收藏
 * @property isMasked Boolean
 * @property profileImg 作者头像URL
 * @property userName 作者名
 * @property illustUploadTimestamp 上传时间
 * @property illustBookStyle UnknownField
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class RankingIllust {
    var bookmarkable = false

    @set:JsonAlias("is_bookmarked")
    var isBookmarked = false

    var rank = 0
    var yesRank = 0

    var attr = ""
    var width = 0
    var height = 0
    var title = ""
    var url = ""
    var tags = listOf<String>()
    var illustId = 0
    var ratingCount = 0
    var illustPageCount = 0
    var viewCount = 0
    var illustType = IllustType.ILLUST

    @set:JsonAlias("is_masked")
    var isMasked = false

    @JsonDeserialize(using = RankingIllustSeriesJsonDeserializer::class)
    var illustSeries: RankingIllustSeries? = null

    var userId = 0
    var userName = ""
    var profileImg = ""

    var date = ""

    var illustUploadTimestamp by Zdt()

    var illustBookStyle: UnknownField = null

    var illustContentType = IllustContentType()
}