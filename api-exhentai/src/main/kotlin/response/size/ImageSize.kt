package kot.gin.retrofit.exhentai.response.size

import java.util.regex.Pattern

/**
 * @author BX-Gin
 * @since 2025/2/14 11:26
 */
class ImageSize {
    var width = 0
    var height = 0


    companion object {
        private val PATTERN = Pattern.compile("(\\d+)\\s*x\\s*(\\d+)")
        fun parse(str: String) = PATTERN.matcher(str).takeIf { it.find() }?.let {
            ImageSize().apply {
                this.width = it.group(1)?.toIntOrNull() ?: 0
                this.height = it.group(2)?.toIntOrNull() ?: 0
            }
        }
    }
}