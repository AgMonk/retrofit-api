package kot.gin.retrofit.response.topic

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.enums.ShowType
import kot.gin.retrofit.enums.TopicDeclare
import kot.gin.retrofit.response.theme.ThemeInfo
import kot.gin.retrofit.response.vote.VoteInfo
import java.time.LocalDate

/**
 * 主题详情(含主楼正文)
 * @property authorCommentNum 作者回复数（显示在只看作者旁边）
 * @property avatarFrame 作者头像框
 * @property badNum 踩数
 * @property categoryId 分类id
 * @property categoryName 分类名称
 * @property commentNum 评论数
 * @property content 主楼内容
 * @property createTime 创建时间
 * @property declare 创作声明
 * @property favorNum 收藏数
 * @property ipLocation ip属地
 * @property isAdmin 是否管理员
 * @property isAuthor 当前用户是否是作者
 * @property isBad 是否踩
 * @property isFavor 是否收藏
 * @property isFollow 是否关注
 * @property isLike 是否点赞
 * @property likeNum 点赞数
 * @property likeUserAvatarFrame 点赞用户头像框
 * @property likeUserAvatars 点赞用户头像
 * @property picList 图片列表
 * @property themeInfo 话题信息
 * @property title 主题标题
 * @property topicId 主题id
 * @property updateTime 更新时间
 * @property userAvatar 用户头像
 * @property userId 用户id
 * @property userLevel 用户等级
 * @property userNickName 用户昵称
 * @property viewNum 浏览数
 * @property vip 是否会员(?)
 * @property userTitle 用户认证，与 [kot.gin.retrofit.response.user.UserDetail.vip] 相同
 * @property endlessFloor 迭代回廊层数
 * @property endlessRank 迭代回廊排名(x%前)
 * @property hasAi 包含AI生成内容
 * @author hjg71
 * @since 2026/4/13 15:00
 */
class TopicDetail {
    /** 作者回复数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var authorCommentNum: String = ""
    var avatarFrame: String = ""
    /** 踩数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var badNum: String = ""
    var categoryId: Int = 0
    var categoryName: String = ""
    /** 评论数：后端高值会格式化为“x.x万”文本（如主题 228 返回 "1.4万"），按文本接收 */
    var commentNum: String = ""
    var content: String = ""
    var createTime: String = ""
    var declare: TopicDeclare = TopicDeclare.FORBIDDEN
    /** 收藏数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var favorNum: String = ""
    var ipLocation: String = ""
        set(value) {
            field = value.trim()
        }

    @set:JsonAlias("is_admin")
    var isAdmin: Boolean = false

    @set:JsonAlias("is_author")
    var isAuthor: Boolean = false

    @set:JsonAlias("is_bad")
    var isBad: Boolean = false

    @set:JsonAlias("is_favor")
    var isFavor: Boolean = false

    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false

    @set:JsonAlias("is_like")
    var isLike: Boolean = false
    /** 点赞数：后端低赞返回数字，高赞会格式化为“x.x万”字符串，故按文本接收 */
    var likeNum: String = ""
    var likeUserAvatarFrame: List<String> = listOf()
    var likeUserAvatars: List<String> = listOf()
    var picList: List<String>? = null
    var themeInfo: List<ThemeInfo> = listOf()
    var title: String = ""
    var topicId: Int = 0
    var updateTime: String = ""
    var userAvatar: String = ""
    var userId: Int = 0
    var userLevel: Int = 0
    var userNickName: String = ""
    var viewNum: String = ""
    var voteInfo: List<VoteInfo> = emptyList()
    var showType: ShowType = ShowType.NORMAL

    @set:JsonAlias("vip")
    var vip: Boolean = false
    var userTitle: String = ""
    var endlessFloor = 0
    var endlessRank = 0

    /** AI 内容状态: 0=无, 1=作者声明包含AI, 2=疑似包含AI, 3=判定包含AI(语义据前端展示逻辑推断) */
    var hasAi: Int = 0
    /** 游戏 UID */
    var gameUid: Int = 0
    /** 展示的战绩类型：0 不展示，1 扩编实练，2 深境回响，3 迭代回廊 */
    var showPlayingType: Int = 0
    /** 扩编实练是否激化 */
    var spStage: Boolean = false
    /** 扩编实练星级 */
    var stageStar: Int = 0
    /** 深境回响评级：C/B/A/S/SS/SSS */
    var esLevel: String = ""

    val createDate: LocalDate
        get() = LocalDate.parse(createTime)
    val updateDate: LocalDate?
        get() = if (updateTime.isEmpty()) null else LocalDate.parse(updateTime)
}

// 响应范例
/*{
        "author_comment_num": 26,
        "avatar_frame": "https://community-cdn.exiliumgf.com/prod/image/1765263021647.gif",
        "bad_num": 2,
        "category_id": 2,
        "category_name": "休息室",
        "comment_num": 297,
        "content": "<div><p>不刻意冲排名，活跃+拿满公会奖励就行</p><p>目前四组都有6椎可露凯和6椎春田助战和6锥AK15</p><p>【第一期前线奖励已拿满】</p><p>【第二期全体一档5%以内排名奖励】</p><p>【第三期全体一档4%以内排名奖励】</p><p>【第四期全体一档3%以内排名奖励】</p><p>【第五期全体一档3%以内排名奖励，一组百大】<br/></p><p>【第六期全体一档3%以内排名奖励，两组百大】</p><p>【第七期全体一档3%以内排名奖励，一组1%排名】</p><p>【第八期全体一档3%以内排名奖励，一组1%排名】<br/></p><p>【第九期全体一档3%以内排名奖励，开摆摸鱼】<br/></p><p>【第十期全体一档4%以内排名奖励，开摆摸鱼】<br/></p><p>【第十一期全体一档4%以内排名奖励，开摆摸鱼】<br/></p><p>【第十二期除新组外全体一档4%以内排名奖励，新组10%，开摆摸鱼】<br/></p><p>【第十三期除新组外全体一档4%以内排名奖励，新组8%，开摆摸鱼】<br/></p><p>【第十四期除新组外全体一档4%以内排名奖励，一组前百，新组7%，开摆摸鱼】<br/></p><p>【第十五期除新组外全体一档3%以内排名奖励，新组5%，开摆摸鱼】<br/></p><p>【第十六期全体一档3%以内排名奖励，包括新组3%，一组前百，开摆摸鱼】</p><p>✔新组，招萌新<img class=\"emoji\" src=\"https://community-cdn.exiliumgf.com/prod/image/1741590760032.png\" alt=\"\" data-href=\"\" style=\"font-size: 0.14rem;\"/><br/></p><p>【班组无任何强度要求，新手也可以，欢迎萌新】</p><p>日常活跃＝每日要务一把➕前线2刀即可【不要求分数】</p><p>群号1093423844</p><p><img class=\"emoji\" src=\"https://community.cdn.sunborngame.com/prod/emoji/让我看看.jpg\" alt=\"\" data-href=\"\"/>欢迎萌新大佬～不定期发放各种小福利哦</p><p>【PS:所有班组福利制品均为自印，且免费赠送】</p><p><img class=\"showImg\" src=\"https://community-cdn.exiliumgf.com/prod/1742193385601.jpeg\" alt=\"\" data-href=\"\"/><br/></p><p><img class=\"showImg\" src=\"https://community.cdn.sunborngame.com/prod/1736420657169.jpeg\" alt=\"\" data-href=\"\" style=\"font-size: 0.14rem;\"/></p><p><img class=\"showImg\" src=\"https://community.cdn.sunborngame.com/prod/1736421571950.gif\" alt=\"\" data-href=\"\"/><img class=\"showImg\" src=\"https://community.cdn.sunborngame.com/prod/1736421600436.jpeg\" alt=\"\" data-href=\"\" style=\"font-size: 0.14rem;\"/><img class=\"showImg\" src=\"https://community.cdn.sunborngame.com/prod/1736421624338.jpeg\" alt=\"\" data-href=\"\" style=\"font-size: 0.14rem;\"/><img class=\"showImg\" src=\"https://community.cdn.sunborngame.com/prod/1736422244748.png\" alt=\"\" data-href=\"\" style=\"font-size: 0.14rem;\"/><br/><br/><br/></p></div>",
        "create_time": "2024-07-31",
        "declare": 0,
        "favor_num": 34,
        "ip_location": "浙江 ",
        "is_admin": false,
        "is_author": false,
        "is_bad": false,
        "is_favor": false,
        "is_follow": false,
        "is_like": true,
        "like_num": 3127,
        "like_user_avatar_frame": [
            "https://community-cdn.exiliumgf.com/prod/image/1765263021647.gif",
            "",
            "",
            "",
            "",
            ""
        ],
        "like_user_avatars": [
            "https://community-cdn.exiliumgf.com/prod/image/1764656075325.png",
            "https://community-cdn.exiliumgf.com/prod/image/1765942180074.png",
            "https://community-cdn.exiliumgf.com/prod/image/1714297567249.png",
            "https://community-cdn.exiliumgf.com/prod/image/1726646465804.png",
            "https://community-cdn.exiliumgf.com/prod/image/1742870986705.png",
            "https://community-cdn.exiliumgf.com/prod/image/1724239035961.png"
        ],
        "pic_list": [
            "https://community-cdn.exiliumgf.com/prod/1742193385601.jpeg",
            "https://community.cdn.sunborngame.com/prod/1736420657169.jpeg",
            "https://community.cdn.sunborngame.com/prod/1736421571950.gif",
            "https://community.cdn.sunborngame.com/prod/1736421600436.jpeg",
            "https://community.cdn.sunborngame.com/prod/1736421624338.jpeg",
            "https://community.cdn.sunborngame.com/prod/1736422244748.png"
        ],
        "theme_info": [],
        "title": "⭐前排3%咸鱼班组招新，来点摸鱼选手一起拿保底",
        "topic_id": 16354,
        "update_time": "2026-04-04",
        "user_avatar": "https://community-cdn.exiliumgf.com/prod/image/1751943797716.png",
        "user_id": 44376,
        "user_level": 12,
        "user_nick_name": "夜夜",
        "view_num": "1.3万",
        "vip": false
    }*/