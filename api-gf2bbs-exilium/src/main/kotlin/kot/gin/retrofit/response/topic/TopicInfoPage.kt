package kot.gin.retrofit.response.topic

/**
 * 主题信息分页查询结果
 * @property list 主题列表
 * @property total 总数
 * @property totalCommentNum 总评论数
 * @property totalViewNum 总浏览数
 * @property nextPage 是否有下一页
 * @property hotValue 分页查询参数，用于下一页查询，初始传0
 * @property lastTid 分页查询参数，用于下一页查询，初始传0
 * @property pubTime 分页查询参数，用于下一页查询，初始传0
 * @property replyTime 分页查询参数，用于下一页查询，初始传0
 * @author hjg71
 * @since 2026/4/13 09:12
 */
class TopicInfoPage {
    var list: List<TopicInfo> = listOf()
    var total: Long = 0
    var totalCommentNum: Long = 0
    var totalViewNum: Long = 0
    var nextPage: Boolean = false
    var lastTid: Long = 0
    var pubTime: Long = 0
    var replyTime: Long = 0
    var hotValue: Long = 0
}

// 响应范例
/*
{
    "hot_value": 70500,
    "last_tid": 123521,
    "list": [
    ],
    "next_page": true,
    "pub_time": 1775967867,
    "reply_time": 1776038706,
    "total": 0,
    "total_comment_num": 913065,
    "total_view_num": 32384823
}*/
