@file:Suppress("MemberVisibilityCanBePrivate")

package kot.gin.retrofit.pixiv.response

/**
 * Emoji
 * @author BX-Gin
 * @since 2025/2/10 17:00
 * @property id Int
 * @property name 名称
 * @property text 输入到文本框的内容
 * @constructor
 */
class PixivEmoji {
    var id = 0
    var name = ""
    val text: String
        get() = "(${name})"
}