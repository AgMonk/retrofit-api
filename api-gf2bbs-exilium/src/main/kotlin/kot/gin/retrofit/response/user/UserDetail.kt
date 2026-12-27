package kot.gin.retrofit.response.user

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import kot.gin.retrofit.enums.BlackType
import kot.gin.retrofit.utils.FlexibleIntDeserializer
import kot.gin.retrofit.utils.FlexibleStringDeserializer

/**
 * 用户详情
 * @property authLock 账号锁
 * @property authType 账号类型
 * @property avatar 头像
 * @property avatarFrame 头像框
 * @property exp 经验
 * @property fans 关注者数量
 * @property favors 收藏数量
 * @property follows 关注数量
 * @property gameCommanderLevel 游戏数据-指挥官等级
 * @property gameNickName 游戏数据-昵称
 * @property gameUid 游戏数据-用户id
 * @property ipLocation IP属地
 * @property isAdmin 是否管理员
 * @property isAuthor 是否为当前用户
 * @property isBlock 是否已屏蔽
 * @property isFollow 是否已关注
 * @property likes 点赞数量
 * @property nextLvExp 下一级经验值
 * @property level 等级
 * @property nickName 昵称
 * @property score 当前积分
 * @property showFans 是否显示粉丝信息
 * @property showFavor 是否显示收藏信息
 * @property showFollow 是否显示关注信息
 * @property showGame 是否显示游戏信息
 * @property signature 个性签名
 * @property uid 用户id
 * @property vip 个人认证
 * @property endlessFloor 迭代回廊层数
 * @property endlessRank 迭代回廊排名(x%前)
 * @author hjg71
 * @since 2026/4/15 10:54
 */
class UserDetail {
    var authLock: Int = 0
    var authType: Int = 0
    var avatar: String = ""
    var avatarFrame: String = ""
    /** 当前头像框ID，无头像框时为 0（后端无头像框时返回空字符串） */
    @set:JsonDeserialize(using = FlexibleIntDeserializer::class)
    var avatarFrameId: Int = 0
    var exp: Int = 0
    /** 粉丝数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var fans: String = ""
    /** 收藏数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var favors: String = ""
    /** 关注数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var follows: String = ""
    var gameCommanderLevel: Int = 0
    var gameNickName: String = ""
    var gameUid: Int = 0
    var ipLocation: String = ""
        set(value) {
            field = value.trim()
        }

    var blackStatus: BlackType = BlackType.FALSE

    @set:JsonAlias("is_admin")
    var isAdmin: Boolean = false

    @set:JsonAlias("is_author")
    var isAuthor: Boolean = false

    @set:JsonAlias("is_block")
    var isBlock: Boolean = false

    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false
    var level: Int = 0
    var likes: String = ""
    var nextLvExp: Int = 0
    var nickName: String = ""
    var score: Int = 0
    var showFans: Boolean = false
    var showFavor: Boolean = false
    var showFollow: Boolean = false
    var showGame: Boolean = false
    var signature: String = ""
    var uid: Int = 0
    /** 个人认证，后端无认证时可能返回空字符串或 false */
    @set:JsonDeserialize(using = FlexibleStringDeserializer::class)
    var vip: String = ""
    var endlessFloor = 0
    var endlessRank = 0
    /** 展示的战绩类型：0 不展示，1 扩编实练，2 深境回响，3 迭代回廊 */
    var showPlayingType: Int = 0
    /** 扩编实练是否激化 */
    var spStage: Boolean = false
    /** 扩编实练星级 */
    var stageStar: Int = 0
    /** 深境回响评级：C/B/A/S/SS/SSS */
    var esLevel: String = ""
    /** 可跳转关注的官号UID（用于完成关注官号任务） */
    var recommendUser: Int? = null

    class P {
        var user: UserDetail = UserDetail()
    }
    // 响应范例
    // {
    //            "auth_lock": 0,
    //            "auth_type": 3,
    //            "avatar": "https://community-cdn.exiliumgf.com/prod/image/1767952042983.png",
    //            "avatar_frame": "",
    //            "exp": 19400,
    //            "fans": 8,
    //            "favors": 30,
    //            "follows": 11,
    //            "game_commander_level": 60,
    //            "game_nick_name": "银之石",
    //            "game_uid": 71264,
    //            "ip_location": "浙江 ",
    //            "is_admin": false,
    //            "is_author": true,
    //            "is_block": false,
    //            "is_follow": false,
    //            "level": 12,
    //            "likes": 1452,
    //            "next_lv_exp": 19400,
    //            "nick_name": "银之石",
    //            "score": 3855,
    //            "show_fans": true,
    //            "show_favor": true,
    //            "show_follow": true,
    //            "show_game": true,
    //            "signature": "1145141919810",
    //            "uid": 10545,
    //            "vip": ""
    //        }
}

