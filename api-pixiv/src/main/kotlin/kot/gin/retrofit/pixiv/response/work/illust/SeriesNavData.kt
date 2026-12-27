package kot.gin.retrofit.pixiv.response.work.illust

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * @author Gin
 * @since 2025/2/9 01:38
 */
class SeriesNavData {
    var order = 0
    var next: Nav? = null
    var prev: Nav? = null
    var seriesId = 0
    var seriesType = ""
    var title = ""

    @set:JsonAlias("isWatched")
    var watched = false

    @set:JsonAlias("isNotifying")
    var notifying = false

    @set:JsonAlias("isConcluded")
    var concluded = false

    @set:JsonAlias("isReplaceable")
    var replaceable = false


    companion object {
        class Nav {
            var id = 0
            var order = 0
            var title = ""
            var available = false
        }
    }
}