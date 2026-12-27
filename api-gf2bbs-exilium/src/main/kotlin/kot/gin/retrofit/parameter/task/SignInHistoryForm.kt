package kot.gin.retrofit.parameter.task

/**
 * 签到领取记录查询表单
 * @param lastId 分页游标, 首页传 0, 后续传上一页响应的 nextId
 * @param pageSize 每页数量, 前端固定 20
 * @author hjg71
 * @since 2026/12/1 12:45
 */
data class SignInHistoryForm(
    val lastId: Long = 0,
    val pageSize: Int = 20,
)
