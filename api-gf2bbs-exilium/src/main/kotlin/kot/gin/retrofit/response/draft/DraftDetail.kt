package kot.gin.retrofit.response.draft

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.enums.TopicDeclare
import kot.gin.retrofit.parameter.vote.VoteAdd
import kot.gin.retrofit.response.theme.ThemeInfo
import kot.gin.retrofit.utils.DateTimeUtils.Companion.CHINESE_DATE_TIME_FORMATTER
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 草稿详情
 * @property draftId 草稿ID
 * @property categoryId 分类ID
 * @property content 内容
 * @property declare 创作声明
 * @property editTime 编辑时间
 * @property pictureList 图片列表
 * @property themeInfo 话题信息
 * @property title 标题
 * @property voteInfo 投票信息
 * @property hasAi 包含AI生成内容
 * @author hjg71
 * @since 2026/4/15 16:33
 */
class DraftDetail {
    var categoryId: Int = 0
    var draftId: Int = 0
    var content: String = ""
    var declare: TopicDeclare = TopicDeclare.FORBIDDEN
    var editTime: String = ""
    var pictureList: List<String>? = null
    var themeInfo: List<ThemeInfo>? = null
    var title: String = ""
    val voteInfo: List<VoteAdd>? = null

    /** AI 内容状态: 0=无, 1=作者声明包含AI, 2=疑似包含AI, 3=判定包含AI(语义据前端展示逻辑推断) */
    var hasAi: Int = 0

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val editTimeZdt get() = editTime.dateTimeToZdt(CHINESE_DATE_TIME_FORMATTER)

    // 响应范例
    // {
    //        "category_id": 2,
    //        "content": "<div><a href=\"https://www.pixiv.net/artworks/130358403\" target=\"_blank\">来源</a><br/><br/><img class=\"showImg\" src=\"https://community-cdn.exiliumgf.com/prod/130358403_p0.png\" alt=\"\" data-href=\"\"/></div>",
    //        "declare": 0,
    //        "draft_id": 11156,
    //        "edit_time": "2026年04月13日 16:22",
    //        "picture_list": [
    //            "https://community-cdn.exiliumgf.com/prod/130358403_p0.png"
    //        ],
    //        "theme_info": [],
    //        "title": "搬运"
    //    }
}