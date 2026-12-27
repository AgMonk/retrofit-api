package kot.gin.retrofit.pixiv.response.result

import kot.gin.retrofit.pixiv.response.user.UserThumbnail
import kot.gin.retrofit.pixiv.response.work.Thumbnails

/**
 * @author BX-Gin
 * @since 2025/2/11 16:08
 */
class RecommendUserResult {
    var recommendUsers = listOf<RecommendUser>()
    var users = listOf<UserThumbnail>()
    var thumbnails = Thumbnails()

    companion object {
        class RecommendUser {
            var userId = 0
            var novelIds = listOf<Int>()
            var illustIds = listOf<Int>()
        }
    }
}