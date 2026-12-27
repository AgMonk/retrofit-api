package kot.gin.retrofit.pixiv.response.user

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * 关注的用户
 * @author BX-Gin
 * @since 2025/2/12 09:27
 * @property commission UserInfo.Companion.CommissionStatus?
 * @property followed 是否被ta关注（回关）
 * @property following 是否已关注
 * @property illusts ta的部分绘画作品
 * @property novels ta的部分小说作品
 * @property profileImageUrl 头像
 * @property userComment 自我介绍
 * @property userName 昵称
 * @property userId 用户名
 * @property blocking 是否屏蔽
 * @property myPixiv 是否为好P友
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class UserFollowing {
    var commission: CommissionStatus? = null
    var followed = false
    var following = false
    var illusts = listOf<IllustThumbnail>()
    var novels = listOf<NovelThumbnail>()
    var profileImageUrl = ""
    var profileImageSmallUrl: UnknownField = null
    var premium: UnknownField = null
    var userComment = ""
    var userName = ""
    var userId = 0

    @set:JsonAlias("isBlocking")
    var blocking = false

    @set:JsonAlias("isMypixiv")
    var myPixiv = false

    class Body {
        var total = 0
        var users = listOf<UserFollowing>()
        var followUserTags: UnknownField = null
        var zoneConfig: UnknownField = null
        var extraData: UnknownField = null
    }
}