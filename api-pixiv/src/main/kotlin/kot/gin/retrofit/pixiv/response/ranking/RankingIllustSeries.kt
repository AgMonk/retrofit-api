package response.ranking

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import kot.gin.retrofit.pixiv.OUTPUT_TIME_FORMAT
import kot.gin.retrofit.pixiv.toZonedDateTime
import java.time.LocalDateTime

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class RankingIllustSeries {
    var illustSeriesCaption: String = ""
    var illustSeriesContentCount: Int = 0
    var illustSeriesContentIllustId: Int = 0
    var illustSeriesContentOrder: Int = 0
    var illustSeriesId: Int = 0
    var illustSeriesTitle: String = ""
    var illustSeriesUserId: Int = 0
    var pageUrl: String = ""

    @JsonFormat(pattern = OUTPUT_TIME_FORMAT)
    var illustSeriesCreateDatetime: LocalDateTime = LocalDateTime.MIN

    @get:JsonFormat(pattern = OUTPUT_TIME_FORMAT)
    val illustSeriesCreateZonedDatetime get() = illustSeriesCreateDatetime.toZonedDateTime()
}