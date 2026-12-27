package kot.gin.retrofit.exhentai.tagtranslation.response

/**
 * 标签属性的不同表示形式
 * @property html 渲染为html代码
 * @property text 纯文本
 * @property raw 原始数据(markdown格式)
 * @property ast  JSON 表示的 MarkDown 的语法树结构(不作解析)
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExTagField {
    var html: String = ""
    var text: String = ""
    var raw: String = ""
    var ast: Any? = null
}