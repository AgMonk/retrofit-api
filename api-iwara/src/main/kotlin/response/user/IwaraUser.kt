package kot.gin.retrofit.iwara.response.user

import kot.gin.retrofit.common.retrofit.UnknownField
import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * 用户信息
 * @property avatar 头像
 * @property createdAt 注册时间
 * @property creatorProgram Boolean
 * @property email 邮箱（仅自己）
 * @property followedBy Boolean
 * @property following Boolean
 * @property friend Boolean
 * @property id ID
 * @property locale IP属地
 * @property name 昵称
 * @property premium Boolean
 * @property premiumUntil UnknownField
 * @property role String
 * @property seenAt 快照时间(?)
 * @property status String
 * @property updatedAt 更新时间
 * @property username 用户名
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class IwaraUser {
    var avatar: UserAvatar? = null
    var createdAt by Zdt()
    var creatorProgram = false
    var email: String? = null
    var followedBy = false
    var following = false
    var friend = false
    var id = ""
    var locale: String? = null
    var name = ""
    var premium = false
    var premiumUntil: UnknownField = null
    var role = ""
    var seenAt by Zdt()
    var status = ""
    var updatedAt by Zdt()
    var username = ""
}