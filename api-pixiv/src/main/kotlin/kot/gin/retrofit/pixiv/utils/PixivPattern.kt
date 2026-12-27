package kot.gin.retrofit.pixiv.utils

import java.util.regex.Pattern

/**
 * Pixiv图片模式工具类
 * @author hjg71
 * @since 2026/8/11 08:34
 */
class PixivPattern {
    companion object {
        val ILLUST_PATTERN_LONG = "(\\d+)-.+_p\\d+".toPattern()
        val ILLUST_PATTERN_NORMAL = "(\\d+)_p\\d+".toPattern()
        val GIF_PATTERN_LONG = "(\\d+)-.+_ugoira".toPattern()
        val GIF_PATTERN_NORMAL = "(\\d+)_ugoira".toPattern()

        fun extractPidFromFilename(filename: String): Int? {
            return (
                    ILLUST_PATTERN_LONG.findGroup(filename)
                        ?: ILLUST_PATTERN_NORMAL.findGroup(filename)
                        ?: GIF_PATTERN_LONG.findGroup(filename)
                        ?: GIF_PATTERN_NORMAL.findGroup(filename)
                    )?.toIntOrNull()
        }

        fun Pattern.findGroup(text: String, index: Int = 1): String? {
            return this.matcher(text).takeIf { it.find() }?.group(index)
        }
    }
}