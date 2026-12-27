package kot.gin.retrofit.pixiv.response.work.illust

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.work.work.WorkSeries

/**
 * 绘画系列
 * @author BX-Gin
 * @since 2025/2/10 11:52
 * @property coverImageSl Int
 * @property description 描述
 * @property url 封面图地址
 * @property contentOrder UnknownField
 * @property watchCount UnknownField
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class IllustSeries : WorkSeries() {
    var coverImageSl = 0
    var description = ""
    var url = ""

    @set:JsonAlias("content_order")
    var contentOrder: UnknownField = null
    var watchCount: UnknownField = null

    @set:JsonAlias("isRestrictedContent")
    var restrictedContent: UnknownField = null
}