package kot.gin.retrofit.parameter.publish

/**
 * 帖子折叠内容块, 随发布/草稿表单的 hideContent 提交
 * @property title 折叠标题
 * @property desc 折叠内容
 * @property hd 创建时间戳(毫秒), 前端用于编辑定位
 * @author hjg71
 * @since 2026/12/1 13:35
 */
data class HideContent(
    val title: String,
    val desc: String,
    val hd: Long? = null,
)
