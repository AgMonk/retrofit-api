package kot.gin.retrofit.pixiv.response.work.work

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.pixiv.response.bookmark.BookmarkData
import kot.gin.retrofit.pixiv.response.enums.AiType
import kot.gin.retrofit.pixiv.response.enums.XRestrict
import kot.gin.retrofit.pixiv.response.work.tag.WorkTags

/**
 * 艺术作品公共字段快照
 * @author BX-Gin
 * @since 2025/2/5 17:21
 * @property profileImageUrl 用户头像
 * @property url 预览图地址
 * @property tags 标签
 * @property updateDate 更新时间
 * @property id 作品ID
 * @property title 标题
 * @property restrict 是否为私有作品
 * @property userId 用户ID
 * @property userName 用户昵称
 * @property xRestrict 限制级别
 * @property userId 作者用户ID
 * @property userName 作者昵称
 * @property bookmarkable 是否可收藏
 * @property bookmarkData 收藏信息
 * @property createDate 创建时间
 * @property aiType 是否为AI生成作品
 * @property description 描述
 */
@Suppress("MemberVisibilityCanBePrivate")
open class WorkThumbnail : WorkBase() {
    var aiType: AiType = AiType.RAW
    var bookmarkData: BookmarkData? = null
    var description = ""
    var id = 0
    var title = ""
    var restrict = false
    var userId = 0
    var visibilityScope = 0
    var userName = ""
    var url = ""

    //    var tags = listOf<String>()
    var tags = WorkTags()

    var profileImageUrl = ""
    var titleCaptionTranslation = TitleCaptionTranslation()

    var createDate by Zdt()

    var updateDate by Zdt()

    @set:JsonAlias("xRestrict")
    var xRestrict = XRestrict.SAFE

    @set:JsonAlias("isBookmarkable")
    var bookmarkable = false

    @set:JsonAlias("isMasked")
    var masked = false

    @set:JsonAlias("isUnlisted")
    var unlisted = false
}
