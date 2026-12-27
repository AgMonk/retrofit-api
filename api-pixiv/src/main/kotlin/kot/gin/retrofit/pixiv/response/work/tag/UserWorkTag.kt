package kot.gin.retrofit.pixiv.response.work.tag

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

/**
 * 用户作品中使用过的标签和数量统计
 * @author BX-Gin
 * @since 2025/2/12 12:12
 * @property tag 标签名
 * @property tagTranslation 标签翻译
 * @property tagYomigana 平假名
 * @property count 使用次数
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class UserWorkTag {
    var tag = ""
    var tagTranslation = ""
    var tagYomigana = ""

    @set:JsonAlias("cnt")
    var count = 0
}