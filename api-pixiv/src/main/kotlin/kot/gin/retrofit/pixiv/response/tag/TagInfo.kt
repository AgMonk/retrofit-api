package kot.gin.retrofit.pixiv.response.tag

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

/**
 * 标签信息
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/11/1 10:11
 * @property description 描述/解释
 * @property thumbnail 头像(封面)缩略图地址
 * @property en 英文信息
 * @property enNew 英文信息（新）
 * @property ja 日文信息
 * @property jaNew 日文信息（新）
 * @property tag 标签名
 * @constructor
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class TagInfo {
    var tag = ""

    @set:JsonAlias("abstract")
    var description: String? = null
    var thumbnail: String? = null

    @set:JsonAlias("is_view_lead_wire")
    var viewLeadWire = false

    var en: LangInfo? = null
    var enNew: LangInfo? = null
    var ja: LangInfo? = null
    var jaNew: LangInfo? = null

    companion object {
        class LangInfo {
            @set:JsonAlias("abstract")
            var description: String? = null
            var tag: String? = null
            var url: String? = null
        }
    }
}
