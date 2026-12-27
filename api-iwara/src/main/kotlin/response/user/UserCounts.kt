package kot.gin.retrofit.iwara.response.user

/**
 * 提醒消息计数
 * @author BX-Gin
 * @since 2025/2/18 09:54
 * @property friendRequests 好友请求
 * @property messages 私信
 * @property notifications 提醒
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class UserCounts {
    var friendRequests: Int = 0
    var messages: Int = 0
    var notifications: Int = 0
}