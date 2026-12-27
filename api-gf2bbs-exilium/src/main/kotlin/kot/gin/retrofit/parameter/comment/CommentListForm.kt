package kot.gin.retrofit.parameter.comment

import kot.gin.retrofit.enums.CommentSortType

/**
 * 查询评论列表表单
 * @property topicId 主题ID
 * @property sort 排序方式
 * @property lastId 最后一条评论ID,来自上次请求, 初始为0, [kot.gin.retrofit.response.comment.CommentInfo.Page.lastId]
 * @property hotValue 热度值, 来自上次请求, 默认为0
 * @property onlyAuthor 是否只显示作者
 * @author hjg71
 * @since 2026/4/13 16:36
 */
data class CommentListForm(
    val topicId: Int,
    val sort: CommentSortType = CommentSortType.DEFAULT,
    val lastId: Int = 0,
    val hotValue: Int = 0,
    val onlyAuthor: Boolean = false,
)