package kot.gin.retrofit.parameter.user

import kot.gin.retrofit.enums.FeedbackType

/**
 * 用户反馈表单
 * @param type 问题类型(必填)
 * @param content 反馈内容, 前端要求不少于 10 字
 * @param contactInfo 联系方式(选填)
 * @param pictureList 反馈截图地址列表, 图片经 publishApi.upload 上传后取其地址
 * @author hjg71
 * @since 2026/12/1 13:05
 */
data class FeedbackForm(
    val type: FeedbackType,
    val content: String,
    val contactInfo: String? = null,
    val pictureList: List<String> = listOf(),
)
