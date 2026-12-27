package kot.gin.retrofit.parameter.comment

/**
 * 查询用户发布的回复表单
 * @property userId 用户ID, 传0表示自己
 * @property lastTid 最后一条主题ID,来自上次请求, 默认为0
 * @property createTime 最后一次创建时间,来自上次请求, 默认为0
 * @property pageNum 页码
 * @property pageSize 页大小, 前端默认 10
 * @author hjg71
 * @since 2026/4/13 17:26
 */
data class UserCommentForm(
    val userId: Int,
    val lastTid: Int = 0,
    val createTime: Long = 0,
    val pageNum: Int = 1,
    val pageSize: Int = 10,
    val sortType: Int = 1,
    val categoryId: Int = 100,
)
/*{
    "user_id": 13763,
    "last_tid": 0,
    "create_time": 0,
    "page_num": 1,
    "page_size": 10
}*/
