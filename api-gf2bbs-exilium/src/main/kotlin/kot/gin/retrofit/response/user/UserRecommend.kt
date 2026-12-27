package kot.gin.retrofit.response.user

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * @author hjg71
 * @since 2026/4/15 15:33
 */
class UserRecommend {
    var avatar: String = ""

    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false

    @set:JsonAlias("is_master")
    var isMaster: Boolean = false
    var nickName: String = ""
    var uid: Int = 0

    // 响应范例
    //{
    //            "avatar": "https://community-cdn.exiliumgf.com/prod/image/1764642630969.png",
    //            "is_follow": false,
    //            "is_master": false,
    //            "nick_name": "hellohappy",
    //            "uid": 10212
    //        }
}