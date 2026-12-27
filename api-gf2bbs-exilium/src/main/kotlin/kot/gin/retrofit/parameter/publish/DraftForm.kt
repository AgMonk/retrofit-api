package kot.gin.retrofit.parameter.publish

import kot.gin.retrofit.enums.TopicDeclare
import kot.gin.retrofit.parameter.vote.VoteAdd
import kot.gin.retrofit.response.theme.ThemeInfo

/**
 * 草稿表单
 * @property draftId 草稿ID 留空为新增，否则为修改
 * @property categoryId 分类ID
 * @property content 内容
 * @property declare 创作声明
 * @property pictures 图片列表, 注意前端字段名为 pictures
 * @property themeInfo 话题信息
 * @property title 标题
 * @property vote 投票信息
 * @property aiContent 包含AI生成内容, 注意前端字段名为 ai_content 而非 has_ai
 * @property code 验证码
 * @property subCategory 官方版面帖子类型(1=活动 2=公告...), 仅官方版面使用
 * @property coverPic 活动封面图, 仅官方活动帖使用
 * @property beginTime 活动开始时间, 仅官方活动帖使用
 * @property endTime 活动结束时间, 仅官方活动帖使用
 * @property hideContent 折叠内容块列表
 * @property removeVote 编辑时移除的投票ID列表
 * @author hjg71
 * @since 2026/4/15 16:44
 */
data class DraftForm(
    var categoryId: Int = 0,
    var draftId: Int? = null,
    var content: String = "",
    var declare: TopicDeclare = TopicDeclare.FORBIDDEN,
    var pictures: List<String>? = null,
    var themeInfo: List<ThemeInfo>? = null,
    var title: String = "",
    var vote: List<VoteAdd>? = null,
    var aiContent: Boolean = false,
    var code: String = "",
    var subCategory: Int = 0,
    var coverPic: String? = null,
    var beginTime: String? = null,
    var endTime: String? = null,
    var hideContent: List<HideContent> = listOf(),
    var removeVote: List<Int>? = null,
)
