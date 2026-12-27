package kot.gin.retrofit.iwara.response.user

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * 用户互动，包括：关注、粉丝、点赞、收藏、评论、喜欢等
 * @author BX-Gin
 * @since 2025/2/18 10:39
 */
class UserInteraction {
    var id = 0
    var createdAt by Zdt()

    @set: JsonAlias("follower")
    var user = IwaraUser()
}