package kot.gin.retrofit.pixiv.response.result

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField

/**
 * @author Gin
 * @since 2025/2/9 14:16
 */
class LatestResult : WorkResult() {
    var page = Page()

    var zoneConfig: UnknownField = null

    companion object {
        class Page {
            var ids = listOf<Int>()
            var tags: UnknownField = null

            @set:JsonAlias("isLastPage")
            var lastPage = false
        }
    }
}