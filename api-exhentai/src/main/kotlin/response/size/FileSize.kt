package kot.gin.retrofit.exhentai.response.size

import java.util.regex.Pattern


/**
 * @author BX-Gin
 * @since 2025/2/14 11:37
 * @property text 原文本
 * @property size 大小(KB，精确到1)
 */
class FileSize {
    var text = ""
    var size = 0L


    companion object {
        private val PATTERN = Pattern.compile("(\\d+\\.\\d+) (\\w)iB")
        private fun Double.kb() = this.toLong()
        private fun Double.mb() = (this * 1024).kb()
        private fun Double.gb() = (this * 1024).mb()

        fun parse(str: String) = PATTERN.matcher(str).takeIf { it.find() }?.let {
            val text = it.group()
            val value = it.group(1).toDouble()
            val size = when (it.group(2)) {
                "G" -> value.gb()
                "M" -> value.mb()
                "K" -> value.kb()
                else -> return null
            }
            FileSize().apply {
                this.text = text
                this.size = size
            }
        }
    }
}