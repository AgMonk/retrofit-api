package kot.gin.retrofit.response.search

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 搜索结果-用户信息
 * @property avatar 用户头像
 * @property fansNum 用户粉丝数量
 * @property isAdmin 是否是管理员
 * @property isFollow 是否关注
 * @property nickName 用户昵称
 * @property uid 用户ID
 * @author Gin
 * @since 2026/4/11 17:34
 */

class UserInfoSearch {
    var avatar: String = ""
    /** 粉丝数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var fansNum: String = ""
    @set:JsonAlias("is_admin")
    var isAdmin: Boolean = false
    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false
    var nickName: String = ""
    var uid: Int = 0
    /** 用户等级 */
    var lv: Int = 0
}

// 响应范例
/*
{
    "avatar": "https://community-cdn.exiliumgf.com/prod/image/1744191079007.png",
    "fans_num": 0,
    "is_admin": false,
    "is_follow": false,
    "nick_name": "Ro",
    "uid": 195910
}*/
