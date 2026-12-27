package kot.gin.retrofit.exhentai.tagtranslation.response

/**
 * 命名空间数据
 * @param T Any?
 * @property data 词汇名->词汇说明
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class NamespaceData<T> : Namespace() {
    var data: LinkedHashMap<String, T> = linkedMapOf()

}