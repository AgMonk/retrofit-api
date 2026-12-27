package kot.gin.retrofit.pixiv.response.result

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField

/**
 * @author BX-Gin
 * @since 2025/2/11 16:51
 */
@Suppress("MemberVisibilityCanBePrivate")
class CommissionResult : WorkResult() {
    var page = Page()
    var zoneConfig: UnknownField = null

    companion object {
        /**
         * 发出的或收到的约稿请求统计
         * @property artworkCount 绘画约稿数量
         * @property artworkRequestIds 绘画约稿请求ID
         * @property novelCount 小说约稿数量
         * @property novelRequestIds 小说约稿请求ID
         * @property plans UnknownField
         * @property inProgressRequestIds 尚未完成的约稿ID
         * @constructor
         */
        class Page {
            @set:JsonAlias("sentArtworkCount", "postArtworkCount")
            var artworkCount = 0

            @set:JsonAlias("sentArtworkRequestIds", "postArtworkRequestIds")
            var artworkRequestIds = listOf<Int>()

            @set:JsonAlias("sentNovelCount", "postNovelCount")
            var novelCount = 0

            @set:JsonAlias("sentNovelRequestIds", "postNovelRequestIds")
            var novelRequestIds = listOf<Int>()

            var plans: UnknownField = null
            var inProgressRequestIds: UnknownField = null
        }
    }
}