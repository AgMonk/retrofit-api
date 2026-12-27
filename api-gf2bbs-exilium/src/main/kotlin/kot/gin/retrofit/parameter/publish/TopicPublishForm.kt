package kot.gin.retrofit.parameter.publish

import kot.gin.retrofit.enums.TopicDeclare
import kot.gin.retrofit.parameter.vote.VoteAdd
import kot.gin.retrofit.response.theme.ThemeInfo

/**
 * 主题发布表单
 * @property categoryId 分类ID
 * @property title 标题
 * @property content 正文
 * @property pictures 图片列表
 * @property declare 创作声明
 * @property themeInfo 话题信息
 * @property code 验证码
 * @property draftId 草稿ID, 如果传入可能会移除对应草稿
 * @property topicId 主题ID, 修改主题时使用
 * @property vote 投票信息
 * @property aiContent 包含AI生成内容, 注意前端字段名为 ai_content 而非 has_ai
 * @property subCategory 官方版面帖子类型(1=活动 2=公告...), 仅官方版面使用
 * @property coverPic 活动封面图, 仅官方活动帖使用
 * @property beginTime 活动开始时间, 仅官方活动帖使用
 * @property endTime 活动结束时间, 仅官方活动帖使用
 * @property hideContent 折叠内容块列表
 * @property removeVote 编辑时移除的投票ID列表, 仅修改主题时使用
 * @author hjg71
 * @since 2026/4/15 16:54
 */
data class TopicPublishForm(
    val categoryId: Int,
    val title: String,
    val content: String,
    val pictures: List<String>,
    val declare: TopicDeclare = TopicDeclare.FORBIDDEN,
    val themeInfo: List<ThemeInfo> = listOf(),
    val code: String = "",
    val draftId: Int? = null,
    val topicId: Int? = null,
    val vote: List<VoteAdd>? = null,
    val aiContent: Boolean = false,
    val subCategory: Int = 0,
    val coverPic: String? = null,
    val beginTime: String? = null,
    val endTime: String? = null,
    val hideContent: List<HideContent> = listOf(),
    val removeVote: List<Int>? = null,
)

// 响应范例
// {
//    "draft_id": 0,
//    "category_id": 7,
//    "title": "连衣裙丹德莱",
//    "content": "<p><a href=\"https://x.com/rnna_7/status/1865993649747587554\" target=\"_blank\">https://x.com/rnna_7/status/1865993649747587554</a><br/></p><p><br/></p><p><img class=\"showImg\" src=\"https://community-cdn.exiliumgf.com/prod/1737697756969.jpeg\" alt=\"\" data-href=\"\"/></p>",
//    "pictures": [],
//    "code": "",
//    "theme_info": [],
//    "declare": 0
//}
