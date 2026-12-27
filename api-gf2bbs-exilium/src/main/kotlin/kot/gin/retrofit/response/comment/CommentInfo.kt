package kot.gin.retrofit.response.comment

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 评论信息
 * @property avatarFrame 头像框
 * @property commentId 评论ID
 * @property commentReply 楼中楼(不建议直接使用该数据来显示，而是使用查询单楼层信息接口，以方便刷新操作)
 * @property content 评论内容
 * @property createTime 创建时间
 * @property dislikeNum 点踩数
 * @property floorNum 楼层数
 * @property ipLocation IP地址
 * @property isAdmin 是否管理员
 * @property isAuthor 是否作者
 * @property isCommentAuthor 是否评论作者
 * @property isDislike 是否点踩
 * @property isLike 是否点赞
 * @property likeNum 点赞数
 * @property picList 图片列表
 * @property replyNum 回复数
 * @property userAvatar 用户头像
 * @property userId 用户ID
 * @property userLevel 用户等级
 * @property userNickName 用户昵称
 * @property vip 是否vip
 * @property createDateTime 创建时间
 * @property replyTo 回复给(昵称)
 * @property replyToUid 回复给(用户ID)
 * @property endlessFloor 迭代回廊层数
 * @property endlessRank 迭代回廊排名(x%前)
 * @author hjg71
 * @since 2026/4/13 16:41
 */
class CommentInfo {
    var avatarFrame: String = ""
    var commentId: Int = 0
    var commentReply: List<CommentInfo> = listOf()
    var content: String = ""
    var createTime: String = ""
    /** 点踩数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var dislikeNum: String = ""
    var floorNum: Int = 0
    var ipLocation: String = ""
        set(value) {
            field = value.trim()
        }

    @set:JsonAlias("is_admin")
    var isAdmin: Boolean = false

    @set:JsonAlias("is_author")
    var isAuthor: Boolean = false

    @set:JsonAlias("is_comment_author")
    var isCommentAuthor: Boolean = false

    @set:JsonAlias("is_dislike")
    var isDislike: Boolean = false

    @set:JsonAlias("is_like")
    var isLike: Boolean = false
    /** 点赞数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var likeNum: String = ""
    var picList: List<String>? = null
    /** 回复数：后端高值可能格式化为“x.x万”文本，按文本接收 */
    var replyNum: String = ""
    var userAvatar: String = ""
    var userId: Int = 0
    var userLevel: Int = 0
    var userNickName: String = ""
    var replyTo: String? = null
    var replyToUid: Int? = null

    @set:JsonAlias("vip")
    var vip: Boolean = false
    var endlessFloor = 0
    var endlessRank = 0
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

    @get:JsonFormat(pattern = DateTimeUtils.DEFAULT_DATE_TIME_PATTERN)
    val createDateTime get() = createTime.dateTimeToZdt()

    class Page {
        var hotValue = 0
        var lastId = 0
        var list: List<CommentInfo> = listOf()
        var nextPage = false
    }
}

// 响应范例
// {
//                "avatar_frame": "",
//                "comment_id": 114719,
//                "comment_reply": [ ],
//                "content": "<div><p>异位减负这件事，是不是一直有玩家在反馈？最后yz和四喜在北兰岛有没有亲口说要减负？结果呢，三张图只能扫一张，还加了食材系统，没有人反对出新内容，但说的异位减负是不是减了个寂寞。多扫两张图也不碍着你们体验新内容，你也知道扫荡卷和出新内容关系不大，那就别把这两件事联系起来，搞得好像yz受了多大委屈一样。</p><p><br/></p></div>",
//                "create_time": "2026-04-11 19:10:14",
//                "dislike_num": 3,
//                "floor_num": 11,
//                "ip_location": "贵州 ",
//                "is_admin": false,
//                "is_author": false,
//                "is_comment_author": false,
//                "is_dislike": false,
//                "is_like": false,
//                "like_num": 4,
//                "pic_list": null,
//                "reply_num": 25,
//                "user_avatar": "https://community-cdn.exiliumgf.com/prod/image/1714297366100.png",
//                "user_id": 981383,
//                "user_level": 2,
//                "user_nick_name": "你水平不够啊",
//                "vip": false
//            }