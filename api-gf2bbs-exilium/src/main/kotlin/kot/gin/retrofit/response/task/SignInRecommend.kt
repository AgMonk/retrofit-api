package kot.gin.retrofit.response.task

/**
 * 签到面板底部推荐的推荐主题
 * @property topicId 主题id
 * @property title 主题标题
 * @property nickName 发布者昵称
 * @property publishTime 发布时间, 形如 "2026-12-01T12:00:00"
 * @property coverPic 封面图
 * @property linkUrl 跳转链接, 为空时可按 topicId 拼接主题详情页地址
 * @property sort 排序权重
 * @author hjg71
 * @since 2026/12/1 12:45
 */
class SignInRecommend {
    var topicId: Long = 0
    var title: String = ""
    var nickName: String = ""
    var publishTime: String = ""
    var coverPic: String? = null
    var linkUrl: String? = null
    var sort: Int = 0
}
