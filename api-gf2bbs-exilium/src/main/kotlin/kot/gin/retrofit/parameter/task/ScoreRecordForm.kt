package kot.gin.retrofit.parameter.task

/**
 * 积分变动记录查询表单，游标分页
 * @param changeType 变动类型：1 获取（+），2 消耗（−）
 * @param pageSize 每页数量，官方前端固定 20
 * @param lastTime 上一页最后一条记录的 log_time，首页传 0
 * @param lastId 上一页最后一条记录的 id，首页传 0
 */
data class ScoreRecordForm(
    val changeType: Int = 1,
    val pageSize: Int = 20,
    val lastTime: Long = 0,
    val lastId: Int = 0,
)