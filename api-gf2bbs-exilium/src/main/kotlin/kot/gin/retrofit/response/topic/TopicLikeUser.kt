package kot.gin.retrofit.response.topic

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 主题点赞用户, 用于主题详情"最近赞过的人"列表
 * @property id 用户id
 * @property avatar 用户头像
 * @property nickName 用户昵称
 * @property isFollow 当前账号是否已关注该用户
 * @author hjg71
 * @since 2026/12/1 13:05
 */
class TopicLikeUser {
    var id: Int = 0
    var avatar: String = ""
    var nickName: String = ""
    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false
}
