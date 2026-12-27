package kot.gin.retrofit.exhentai.tagtranslation.output

import kot.gin.retrofit.exhentai.tagtranslation.response.ExTag

/**
 * 整合 ExTag 数据
 * @author BX-Gin
 * @since 2025/2/17 11:48
 * @property namespace 命名空间
 * @property key 标签名(英文)
 * @property name 标签名(中文)
 * @property introMd 介绍(md格式)
 * @property introHtml 介绍(HTML格式)
 * @property linksMd 相关链接(md格式)
 * @property linksHtml 相关链接(HTML格式)
 * @property fullName 完整名称
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExTagData() {
    var namespace = ""
    var key = ""
    var name = ""
    var introMd = ""
    var introHtml = ""
    var linksMd: String? = null
    var linksHtml: String? = null

    val fullName
        get() = "$namespace:$key"


    constructor(namespace: String, entry: Map.Entry<String, ExTag>) : this() {
        this.namespace = namespace
        this.key = entry.key
        val exTag = entry.value
        this.name = exTag.name?.raw ?: ""

        exTag.intro?.let { f ->
            this.introMd = f.raw
            this.introHtml = f.html
        }

        exTag.links?.let { f ->
            this.linksMd = f.raw.takeIf { it.isNotEmpty() }
            this.linksHtml = f.html.takeIf { it.isNotEmpty() }
        }

    }
}