package kot.gin.retrofit.parameter.publish

/**
 * 评论表单
 * @property topicId 主题ID
 * @property content 内容
 * @property commentId 评论ID，如果在楼中楼中回复则使用
 * @property commentSubId 子评论ID，如果在楼中楼中回复他人则使用
 * @property code 验证码
 * @author hjg71
 * @since 2026/4/16 08:36
 */
data class CommentForm(
    val topicId: Int,
    val content: String,
    val commentId: Int = 0,
    val commentSubId: Int = 0,
    val code: String = "",
) {

// 响应范例
// {
//    "comment_id": 0,
//    "content": "<p><img class=\"emoji\" src=\"https://community.cdn.sunborngame.com/prod/image/1728900300150.png\" alt=\"\" data-href=\"\"/></p>",
//    "code": "",
//    "comment_sub_id": 0,
//    "topic_id": 38518
//}
}