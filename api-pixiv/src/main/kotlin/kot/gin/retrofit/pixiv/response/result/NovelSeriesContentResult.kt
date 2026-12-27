package kot.gin.retrofit.pixiv.response.result

import kot.gin.retrofit.pixiv.response.work.novel.NovelSeriesContent

/**
 * @author BX-Gin
 * @since 2025/2/10 15:09
 */
class NovelSeriesContentResult : WorkResult() {
    var page = Page()

    companion object {
        class Page {
            var seriesContents = listOf<NovelSeriesContent>()
        }
    }
}