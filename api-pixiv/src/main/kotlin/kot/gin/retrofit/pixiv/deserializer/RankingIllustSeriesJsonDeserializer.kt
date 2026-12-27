package kot.gin.retrofit.pixiv.deserializer

import com.fasterxml.jackson.core.JsonParser
import response.ranking.RankingIllustSeries

/**
 * @author BX-Gin
 * @since 2025/2/10 11:19
 */
class RankingIllustSeriesJsonDeserializer : BooleanJsonDeserializer<RankingIllustSeries>() {
    override fun transform(text: String, jsonParser: JsonParser): RankingIllustSeries =
        jsonParser.readValueAs(RankingIllustSeries::class.java)
}