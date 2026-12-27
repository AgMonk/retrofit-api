package kot.gin.retrofit.aria2.parameter

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * 任务选项，本类字段仅映射了 aria2 的部分选项，更多选项请自行查看 [aria2文档](https://aria2.github.io/manual/en/html/aria2c.html)
 * @author Gin
 * @since 2025/2/20 00:32
 * @property dir 下载目录
 * @property out 文件名
 * @property referer  referer header
 * @property httpsProxy https 代理
 * @property followTorrent 是否跟随下载种子内容，可选值: true | false | mem
 * @property `continue` 是否开启断点续传
 */
class TaskOption : LinkedHashMap<String, String?>() {
    var dir: String? by optionField()
    var referer: String? by optionField()
    var httpsProxy: String? by optionField()
    var out: String? by optionField()
    var `continue`: Boolean? by optionField()
    var followTorrent: String? by optionField()


    companion object {
        val fileNameInvalidChars = "[<>:\"/\\\\|?*\\x00-\\x1f]+".toRegex()

        fun sanitizeFileName(text: String): String {
            return text.replace(fileNameInvalidChars, "_")
        }

        private fun kebabCaseKey(property: KProperty<*>): String {
            return property.name.replace(Regex("([A-Z])"), "-$1").lowercase()
        }

        /**
         * 委托方法，用于映射 [TaskOption] 的字段与其中的key。
         * @param T String?
         * @return `<no name provided>`<T>
         */
        private fun <T> optionField() = object : ReadWriteProperty<MutableMap<String, String?>, T?> {
            override fun getValue(thisRef: MutableMap<String, String?>, property: KProperty<*>): T? {
                val key = kebabCaseKey(property)
                val value = thisRef[key] ?: return null
                @Suppress("UNCHECKED_CAST")
                return when (property.returnType.classifier) {
                    Boolean::class -> value.toBooleanStrictOrNull()
                    Int::class -> value.toIntOrNull()
                    else -> value
                } as? T
            }

            override fun setValue(thisRef: MutableMap<String, String?>, property: KProperty<*>, value: T?) {
                val key = kebabCaseKey(property)
                thisRef[key] = value?.toString()?.let { text ->
                    if (key == "out") sanitizeFileName(text) else text
                }
            }
        }


    }
}