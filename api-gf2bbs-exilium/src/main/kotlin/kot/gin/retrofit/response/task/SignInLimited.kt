package kot.gin.retrofit.response.task

/**
 * 限定签到活动, 与普通签到并行, 各自独立日历与奖励
 * @property detail 活动的月历数据; 兼容说明: 前端存在 limited 本身即月历数据(无 detail 包裹)的旧格式,
 * 如遇该格式 detail 反序列化结果为 null
 * @property startTime 活动开始时间, 形如 "2026-12-01 00:00"
 * @property endTime 活动结束时间, 形如 "2026-12-31 23:59", 前端展示为 "维护后~MM-dd HH:mm"
 * @author hjg71
 * @since 2026/12/1 12:45
 */
class SignInLimited {
    var detail: SignInMonth? = null
    var startTime: String? = null
    var endTime: String? = null
}
