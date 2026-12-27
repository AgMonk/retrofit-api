package kot.gin.retrofit.exhentai.tagtranslation.response

/**
 * 命名空间前置说明
 * @author BX-Gin
 * @since 2025/2/17 10:42
 * @property  description 描述
 * @property  copyright 内容版权信息
 * @property  abbr 命名空间简称
 * @property  key 命名空间名称(英文)
 * @property  name 命名空间名称(中文)
 * @property  rules 内容书写规则
 * @property  aliases 别名
 */
@Suppress("MemberVisibilityCanBePrivate")
class FrontMatters {
    var description: String = ""
    var key: String = ""
    var name: String = ""
    var rules: List<String> = listOf()

    var aliases: List<String>? = null
    var copyright: String? = null
    var abbr: String? = null
    var example: Example? = null

    class Example {
        var intro: String = ""
        var links: String = ""
        var name: String = ""
        var raw: String = ""
    }
}