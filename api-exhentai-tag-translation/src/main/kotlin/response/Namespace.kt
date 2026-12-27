package kot.gin.retrofit.exhentai.tagtranslation.response

/**
 * 命名空间
 * @property count data字段的数据数量
 * @property namespace 命名空间名称
 * @property frontMatters 前置说明
 * @author BX-Gin
 * @since 2025/2/17 10:41
 */
@Suppress("MemberVisibilityCanBePrivate")
open class Namespace {
    var count = 0
    var namespace = ""
    var frontMatters = FrontMatters()
}