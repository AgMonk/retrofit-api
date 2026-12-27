package kot.gin.retrofit.pixiv.response.result

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField

/**
 * @author BX-Gin
 * @since 2025/2/10 11:49
 */
class IllustSeriesResult : WorkResult() {
    var page = Page()
    var extraData: UnknownField = null
    var zoneConfig: UnknownField = null

    companion object {
        class Page {
            @set:JsonAlias("isNotifying")
            var notifying = false

            @set:JsonAlias("isSetCover")
            var setCover = false

            @set:JsonAlias("isWatched")
            var watched = false
            var otherSeriesId = 0
            var recentUpdatedWorkIds = listOf<Int>()
            var series: List<Series> = listOf()
            var seriesId: Int = 0
            var total: Int = 0
        }

        class Series {
            var order = 0
            var workId = 0
        }
    }
}