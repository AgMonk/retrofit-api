package kot.gin.retrofit.response.message

/**
 * 提醒消息数量
 * @property commentUnreadNum 评论提醒数量
 * @property followUnreadNum 关注提醒数量
 * @property likeUnreadNum 点赞提醒数量
 * @property noticeUnreadNum 通知提醒数量
 * @author Gin
 * @since 2026/4/11 02:49
 */

class UnreadNums {
    var commentUnreadNum: Int = 0
    var followUnreadNum: Int = 0
    var likeUnreadNum: Int = 0
    var noticeUnreadNum: Int = 0
    val total get() = commentUnreadNum + followUnreadNum + likeUnreadNum + noticeUnreadNum
}

// 响应范例
/*{
"comment_unread_num": 0,
"follow_unread_num": 0,
"like_unread_num": 0,
"notice_unread_num": 0
}*/