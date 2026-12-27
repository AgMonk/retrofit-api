package kot.gin.retrofit.pixiv.response.comment

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.pixiv.PARSE_TIME_FORMAT
import kot.gin.retrofit.pixiv.response.setting.StampItem
import kot.gin.retrofit.pixiv.toZonedDateTime
import java.time.LocalDateTime

/**
 * 作品评论类，用于表示和管理对作品的评论信息
 *
 * @property comment 评论内容
 * @property commentParentId 评论的父评论ID，如果没有父评论则为null
 * @property commentRootId 评论的根评论ID，如果没有根评论则为null
 * @property editable 表示当前用户是否可以编辑该评论
 * @property hasReplies 表示当前评论是否有回复
 * @property deletedUser 表示当前用户是否已被删除
 * @property id 评论的ID
 * @property img 评论用户的头像URL
 * @property replyToUserId 被回复用户的ID，如果没有回复用户则为null
 * @property replyToUserName 被回复用户的用户名，如果没有回复用户则为null
 * @property stampId 评论使用的表情贴图ID，如果没有使用表情贴图则为null
 * @property stampLink 评论使用的表情贴图的链接，如果没有使用表情贴图则为null
 * @property userId 评论用户的ID
 * @property userName 评论用户的用户名
 * @property commentDate 评论的日期和时间，遵循东九区时间
 * @property commentDateTime 评论的日期和时间，转换为系统默认时区的ZonedDateTime对象
 */
class WorkComment {
    var comment: String = ""
    var commentParentId: Int? = null
    var commentRootId: Int? = null
    var editable = false
    var id = 0
    var img = ""
    var replyToUserId: Int? = null
    var replyToUserName: String? = null
    var stampId: StampItem? = null
    var stampLink: String? = null
    var userId = 0
    var commentUserId = 0
    var userName = ""
    var hasReplies: Boolean? = null

    @set:JsonAlias("isDeletedUser")
    var deletedUser: Boolean? = null

    @JsonFormat(pattern = PARSE_TIME_FORMAT)
    var commentDate: LocalDateTime = LocalDateTime.MIN

    @get:JsonFormat(pattern = PARSE_TIME_FORMAT)
    val commentDateTime get() = commentDate.toZonedDateTime()

    /**
     * 评论体类，用于封装多个评论信息及是否还有下一页评论的标志
     *
     * @property comments 评论列表
     * @property hasNext 是否还有下一页评论
     */
    class Body {
        var comments = listOf<WorkComment>()
        var hasNext = false
    }
}
