package kot.gin.retrofit.pixiv.response.user

import kot.gin.retrofit.pixiv.UnknownField

/**
 * 用户完整信息
 * @author BX-Gin
 * @since 2025/2/11 15:32
 * @property age 年龄
 * @property birthDay 生日
 * @property canSendMessage 是否可以私信
 * @property comment 自我介绍
 * @property commentHtml 自我介绍HTML
 * @property followedBack 是否回关
 * @property following 是否已关注
 * @property gender 性别
 * @property group 所属群组
 * @property job 工作
 * @property mypixivCount 好P友数量
 * @property official 是否为官方
 * @property region IP属地
 * @property social 社交媒体
 * @property webpage 个人主页
 * @property workspace [UnknownField]
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class UserInfoFull : UserInfo() {
    var age: Age = Age()
    var birthDay: BirthDay = BirthDay()
    var canSendMessage = false
    var comment = ""
    var commentHtml = ""
    var followedBack = false
    var following = 0
    var gender: Gender = Gender()
    var group: List<UserGroup>? = null
    var job: Job = Job()
    var mypixivCount = 0
    var official = false
    var region: Region = Region()
    var social: Social? = null
    var publisher: UnknownField = null
    var webpage: String? = null
    var workspace: UnknownField = null

    companion object {
        class Age {
            var name: String? = null
            var privacyLevel: Int? = null
        }

        class BirthDay {
            var name: String? = null
            var privacyLevel: Int? = null
        }

        class Gender {
            var name: String? = null
            var privacyLevel: Int? = null
        }

        class Job {
            var name: String? = null
            var privacyLevel: Int? = null
        }

        class Region {
            var name: String? = null
            var prefecture: UnknownField = null
            var privacyLevel: Int? = null
            var region: String? = null
        }

        class Url {
            var url = ""
        }

        class Social {
            var twitter: Url? = null
        }
    }
}