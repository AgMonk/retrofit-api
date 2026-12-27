package kot.gin.retrofit.pixiv.response.work.work

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * 作品系列公共字段
 * @author BX-Gin
 * @since 2025/2/10 14:35
 * @property id id
 * @property total 作品总数
 * @property title 标题
 * @property caption 说明
 * @property notifying Boolean
 * @property watched 是否已看过
 * @property firstId 第一个作品ID
 * @property latestId 最新作品ID
 * @property userId 作者用户ID
 * @property createDate 创建时间
 * @property updateDate 更新时间
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
open class WorkSeries {
    var id = 0
    var total = 0
    var title = ""
    var caption = ""

    @set:JsonAlias("isNotifying")
    var notifying = false

    @set:JsonAlias("isWatched")
    var watched = false

    @set:JsonAlias("firstIllustId", "firstNovelId")
    var firstId = 0

    @set:JsonAlias("latestIllustId", "latestNovelId")
    var latestId = 0

    var userId = 0

    var createDate by Zdt()
    var updateDate by Zdt()
}