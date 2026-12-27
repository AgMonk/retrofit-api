package kot.gin.retrofit.pixiv.response.user

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 约稿状态
 * @property acceptRequest 是否接受约稿
 * @property isSubscribedReopenNotification 是否订阅了状态更新通知
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class CommissionStatus {
    var acceptRequest = false

    @set:JsonAlias("isSubscribedReopenNotification")
    var isSubscribedReopenNotification = false
}