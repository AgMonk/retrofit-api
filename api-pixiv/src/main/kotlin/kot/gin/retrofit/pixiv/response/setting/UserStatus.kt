package kot.gin.retrofit.pixiv.response.setting

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.PixivEmoji

/**
 * 个人设置
 * @author BX-Gin
 * @since 2025/2/10 16:58
 * @property adsDisabled 是否关闭广告
 * @property age 年龄
 * @property emojiSeries 可用emoji列表
 * @property hideAiWorks 是否隐藏AI生成作品
 * @property illustMaskRules List<Any?>
 * @property isIllustCreator 是否为绘画创作者
 * @property isLoggedIn 是否已登录
 * @property isNovelCreator 是否为小説创作者
 * @property location 所在地
 * @property profileImg 头像
 * @property readingStatusEnabled 是否记录作品浏览进度
 * @property sensitiveViewSetting 是否显示可能包含敏感内容的作品
 * @property showAds 是否显示广告
 * @property stampSeries 可用的表情贴图分组
 * @property twitterAccount 是否关联了Twitter账号
 * @property userAccount 用户账号名
 * @property userBirth 生日
 * @property userCreateTime 注册时间
 * @property userId 用户ID
 * @property userMailAddress 邮箱
 * @property userName 用户昵称
 * @property userPremium String
 * @property userStatus String
 * @property userXRestrict 观看作品的限制级别
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class UserStatus {
    var adsDisabled = false
    var age = 0
    var emojiSeries = listOf<PixivEmoji>()
    var hideAiWorks = false
    var location = ""
    var profileImg: ProfileImg = ProfileImg()
    var readingStatusEnabled = false
    var sensitiveViewSetting = 0
    var showAds = false
    var stampSeries: List<StampGroup> = listOf()
    var twitterAccount = false
    var userAccount: String = ""
    var userBirth: String = ""
    var userCreateTime: String = ""
    var userId = 0
    var userMailAddress: String = ""
    var userName: String = ""
    var userPremium: String = ""
    var userStatus: String = ""
    var userXRestrict: String = ""

    @set:JsonAlias("is_illust_creator")
    var illustCreator = false

    @set:JsonAlias("is_logged_in")
    var loggedIn = false

    @set:JsonAlias("is_novel_creator")
    var novelCreator = false

    var illustMaskRules: UnknownField = null

    var profileImgAppCheckStatus: UnknownField = null

    var profileImgMaskRuleSet: UnknownField = null

    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
    class Body {
        var userStatus: UserStatus = UserStatus()
    }

    companion object {

        class ProfileImg {
            var main: String = ""
        }
    }
}

