package kot.gin.retrofit.response.topic

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.response.theme.ThemeInfo
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 主题信息, 来自[kot.gin.retrofit.api.TopicApi.list]
 * @property avatarFrame 头像框
 * @property categoryId 分类ID
 * @property categoryName 分类名称
 * @property commentNum 评论数量
 * @property content 内容(经过精简化)
 * @property createTime 创建时间
 * @property isAdmin 是否是管理员
 * @property isAuthor 当前用户是否是作者
 * @property isFollow 是否关注
 * @property isLike 是否点赞
 * @property likeNum 点赞数量
 * @property picList 图片列表
 * @property themeInfo 话题信息
 * @property title 标题
 * @property topicId 主题ID
 * @property userAvatar 用户头像
 * @property userId 用户ID
 * @property userLevel 用户等级
 * @property userNickName 用户昵称
 * @property vip 是否是会员
 * @property beginTime 开始时间(当主题是活动时有值)
 * @property endTime 结束时间(当主题是活动时有值)
 * @property userTitle 用户认证，与 [kot.gin.retrofit.response.user.UserDetail.vip] 相同
 * @property endlessFloor 迭代回廊层数
 * @property endlessRank 迭代回廊排名(x%前)
 * @author hjg71
 * @since 2026/4/13 09:00
 */
class TopicInfo {
    var avatarFrame: String = ""
    var categoryId: Int = 0
    var categoryName: String = ""
    /** 评论数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var commentNum: String = ""
    var content: String = ""
    var createTime: String = ""

    @set:JsonAlias("is_admin")
    var isAdmin: Boolean = false

    @set:JsonAlias("is_author")
    var isAuthor: Boolean = false

    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false

    @set:JsonAlias("is_favor")
    var isFavor: Boolean = false

    @set:JsonAlias("is_like")
    var isLike: Boolean = false
    /** 点赞数：后端低赞返回数字，高赞会格式化为“x.x万”字符串，故按文本接收 */
    var likeNum: String = ""
    var picList: List<String>? = null
    var themeInfo: List<ThemeInfo> = listOf()
    var title: String = ""
    var topicId: Int = 0
    var userAvatar: String = ""
    var userId: Int = 0
    var userLevel: Int = 0
    var userNickName: String = ""
    var userTitle: String = ""

    var beginTime: String? = null
    var endTime: String? = null
    var endlessFloor = 0
    var endlessRank = 0
    /** AI 内容状态: 0=无, 1=作者声明包含AI, 2=疑似包含AI, 3=判定包含AI */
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
    /** 主题状态（列表接口字段） */
    var status: Int = 0

    @set:JsonAlias("vip")
    var vip: Boolean = false

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val createDateTime get() = createTime.dateTimeToZdt()

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val beginDateTime get() = beginTime?.dateTimeToZdt()

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val endDateTime get() = endTime?.dateTimeToZdt()
}

// 响应范例
/*
{
    "avatar_frame": "",
    "category_id": 2,
    "category_name": "休息室",
    "comment_num": 1,
    "content": "[表情]",
    "create_time": "2026-04-13 08:56:56",
    "is_admin": false,
    "is_author": false,
    "is_favor": false,
    "is_follow": false,
    "is_like": false,
    "like_num": 4,
    "pic_list": [
    "https://community-cdn.exiliumgf.com/prod/1776041808854.jpeg"
    ],
    "theme_info": [],
    "title": "最尊重铁血的人形（）",
    "topic_id": 123613,
    "user_avatar": "https://community-cdn.exiliumgf.com/prod/image/1742871656482.png",
    "user_id": 14009,
    "user_level": 12,
    "user_nick_name": "唯心唯念",
    "vip": false
}*/
