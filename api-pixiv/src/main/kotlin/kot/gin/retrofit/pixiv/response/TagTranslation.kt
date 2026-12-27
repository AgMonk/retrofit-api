package kot.gin.retrofit.pixiv.response

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

/**
 * 标签翻译
 * @author BX-Gin
 * @since 2025/2/8 17:29
 * @property en 英文
 * @property ko 韩文
 * @property zh 简体中文
 * @property romaji 罗马拼音
 * @property zhTw 繁体中文
 * @property th 泰文
 * @property ms 马来语
 * @constructor
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
@Suppress("MemberVisibilityCanBePrivate")
class TagTranslation {
    var en: String? = null
    var ko: String? = null
    var zh: String? = null
    var romaji: String? = null
    var th: String? = null
    var ms: String? = null
    var zhTw: String? = null
}