package kot.gin.retrofit.response.search

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.response.theme.ThemeInfo
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 搜索主题信息
 * @property categoryId 分类id
 * @property categoryName 分类名称
 * @property commentNum 评论数量
 * @property content 内容
 * @property createTime 创建时间
 * @property isAdmin 是否是管理员
 * @property isAuthor 当前用户是否是作者
 * @property isFavor 是否收藏
 * @property isFollow 是否关注
 * @property isLike 是否点赞
 * @property likeNum 点赞数量
 * @property picList 图片列表
 * @property themeInfo 主题信息
 * @property title 标题
 * @property topicId 主题id
 * @property userAvatar 用户头像
 * @property userId 用户id
 * @property userLevel 用户等级
 * @property userNickName 用户昵称
 * @author Gin
 * @since 2026/4/11 17:18
 */

class TopicSearch {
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
    @set:JsonAlias("is_favor")
    var isFavor: Boolean = false
    @set:JsonAlias("is_follow")
    var isFollow: Boolean = false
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
    /** AI 内容状态: 0=无, 1=作者声明包含AI, 2=疑似包含AI, 3=判定包含AI */
    var hasAi: Int = 0
    var gameUid: Int = 0
    /** 展示的战绩类型：0 不展示，1 扩编实练，2 深境回响，3 迭代回廊 */
    var showPlayingType: Int = 0
    var spStage: Boolean = false
    var stageStar: Int = 0
    var esLevel: String = ""
    var endlessFloor: Int = 0

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val createDateTime get() = createTime.dateTimeToZdt()
}

// 响应范例
/*
{
    "category_id": 7,
    "category_name": "同人",
    "comment_num": 2,
    "content": "指挥官:“RO，呵呵呵呵”RO：“SOPⅡ！”指挥官:“给我个答复吧，是为sopⅡ交出变身道具呢，还是效忠于我，拿到正版玩具呢？”（扔出假面骑士腰带）（捡起假面骑士腰带）RO（陷入回忆）16鸽:“RO？”RO:“嘶...呜呜呜...哈↑哈↓哈↑哈↓，那喇叭，口袋一蛙齐拖次（叮！）阿那达呢，阻塞哦！！！次卡哦！！！（翻译，我将效忠于你）”指挥官:“所以我说你们这群人形真是有趣啊，哈，我决定不破坏送给你们的腰带了哈哈哈哈哈哈哈”（头朝天，双手张开）指挥官:“RO。”（扔出驱动器）RO（接住，摇一摇）“Rabbit”，“Tank”，最佳搭配，“Are you ready ？”“henshin！”“钢之访月者”“Rabbit, tank”“yeah”“さぁ、実験を始めようか”指挥官:“好了，尽情把玩你的xx正版玩具吧 ”RO:“哈↑哈↓哈↑哈↓哈↗哈↘哈↗哈↘哈↗”真神金[表情]",
    "create_time": "2024-07-03 20:39:34",
    "is_admin": false,
    "is_author": false,
    "is_favor": false,
    "is_follow": false,
    "is_like": false,
    "like_num": 16,
    "pic_list": [],
    "theme_info": [],
    "title": "RO:我将效忠于你【创作者激励】",
    "topic_id": 10017,
    "user_avatar": "https://community.cdn.sunborngame.com/prod/image/1714297348449.png",
    "user_id": 12627,
    "user_level": 11,
    "user_nick_name": "艾伦耶格尔"
}*/
