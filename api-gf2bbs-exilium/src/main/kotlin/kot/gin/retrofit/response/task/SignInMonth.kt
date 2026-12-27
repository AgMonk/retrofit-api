package kot.gin.retrofit.response.task

/**
 * 月签到数据, 同时用于普通签到(normal)与限定签到(limited.detail)
 * @property year 年
 * @property month 月
 * @property today 今天几号
 * @property totalDays 本月总天数
 * @property signedCount 已签天数(含补签)
 * @property days 每日奖励明细, 含签到/补签状态
 * @property todaySigned 今日是否已签到
 * @property todayRepaired 今日是否已补签
 * @property repairRemain 剩余补签次数
 * @property repairCount 已补签次数
 * @property nextSignReward 下一次签到奖励, 缺省时前端取 days[signedCount]
 * @property repairReward 补签奖励, 缺省时前端取 days[signedCount]
 * @property canRepair 是否可补签
 * @author hjg71
 * @since 2026/12/1 12:45
 */
class SignInMonth {
    var year: Int = 0
    var month: Int = 0
    var today: Int = 0
    var totalDays: Int = 0
    var signedCount: Int = 0
    var days: List<SignInRewardDay> = listOf()
    var todaySigned: Boolean = false
    var todayRepaired: Boolean = false
    var repairRemain: Int = 0
    var repairCount: Int = 0
    var nextSignReward: SignInRewardDay? = null
    var repairReward: SignInRewardDay? = null
    var canRepair: Boolean = false
}
