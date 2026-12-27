package kot.gin.retrofit.pixiv.response.user

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField

/**
 * 用户信息（基础）
 * @author BX-Gin
 * @since 2025/2/11 15:26
 * @property background 背景
 * @property commission 约稿相关状态
 * @property image 头像地址（小）
 * @property imageBig 头像地址（大）
 * @property isBlocking Boolean
 * @property isFollowed Boolean
 * @property isMyPixiv Boolean
 * @property name 昵称
 * @property partial Int
 * @property premium Boolean
 * @property userId 用户ID
 * @property sketchLiveId UnknownField
 * @property sketchLives List<UnknownField>
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
open class UserInfo {
    var background: Background? = null
    var commission: CommissionStatus? = null
    var image = ""
    var imageBig = ""
    var userId = 0
    var name = ""
    var partial = 0
    var premium = false
    var sketchLiveId: UnknownField = null
    var sketchLives: UnknownField = null

    @set:JsonAlias("isFollowed")
    var followed = false

    @set:JsonAlias("isBlocking")
    var blocking = false

    @set:JsonAlias("isMypixiv")
    var myPixiv = false

    companion object {
        class Background {
            var color: UnknownField = null
            var repeat: UnknownField = null
            var url = ""

            @set:JsonAlias("isPrivate")
            var private = false
        }
    }
}
