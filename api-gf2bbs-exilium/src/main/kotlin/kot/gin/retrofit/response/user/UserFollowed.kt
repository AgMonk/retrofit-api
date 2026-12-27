package kot.gin.retrofit.response.user

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 关注的用户
 * @author hjg71
 * @since 2026/4/15 15:25
 */
class UserFollowed {
    var avatar: String = ""
    var id: Int = 0

    @set:JsonAlias("is_admin")
    var isAdmin: Boolean = false

    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false
    var nickName: String = ""
    var vip: Boolean = false

    // 响应范例
    //{
    //                "avatar": "https://community-cdn.exiliumgf.com/prod/image/闪电.jpg",
    //                "id": 10004,
    //                "is_admin": true,
    //                "is_follow": true,
    //                "nick_name": "少前2：追放",
    //                "vip": false
    //            }
}