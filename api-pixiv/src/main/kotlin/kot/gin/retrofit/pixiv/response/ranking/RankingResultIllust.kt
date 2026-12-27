package kot.gin.retrofit.pixiv.response.ranking

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonNaming
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.deserializer.BooleanIntJsonDeserializer
import kot.gin.retrofit.pixiv.deserializer.BooleanStringJsonDeserializer
import kot.gin.retrofit.pixiv.parameter.RankingContent
import kot.gin.retrofit.pixiv.parameter.RankingMode
import java.time.LocalDate

/**
 * 绘画排名结果
 * @author BX-Gin
 * @since 2025/2/10 10:06
 * @property content 正文类型
 * @property mode 排行榜模式
 * @property rankTotal 排名总数
 * @property date 当前日期
 * @property nextDate 下一个日期
 * @property prevDate 上一个日期
 * @property page 当前页数
 * @property next 下一个页数
 * @property prev 上一个页数
 * @property contents 排名绘画信息
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class RankingResultIllust {
    var content = RankingContent.ILLUST
    var mode = RankingMode.DAILY
    var rankTotal = 0

    @JsonFormat(pattern = "yyyyMMdd")
    var date: LocalDate = LocalDate.MIN

    @JsonDeserialize(using = BooleanStringJsonDeserializer::class)
    var nextDate: String? = null

    @JsonDeserialize(using = BooleanStringJsonDeserializer::class)
    var prevDate: String? = null

    var page = 0

    @JsonDeserialize(using = BooleanIntJsonDeserializer::class)
    var next: Int? = null

    @JsonDeserialize(using = BooleanIntJsonDeserializer::class)
    var prev: Int? = null

    var meta: UnknownField = null

    var dateRangeText: UnknownField = null

    var zoneConfig: UnknownField = null

    var contents = listOf<RankingIllust>()
}