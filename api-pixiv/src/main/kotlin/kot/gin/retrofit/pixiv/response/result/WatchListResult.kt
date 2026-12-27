package kot.gin.retrofit.pixiv.response.result

import kot.gin.retrofit.pixiv.UnknownField

/**
 * 追更结果
 * @author BX-Gin
 * @since 2025/2/10 16:04
 */
class WatchListResult : WorkResult() {
    var page = Page()
    var zoneConfig: UnknownField = null
    var extraData: UnknownField = null

    companion object {
        class Page {
            var maxPage = 0
            var total = 0
            var watchedSeriesIds = listOf<Int>()
        }
    }
}