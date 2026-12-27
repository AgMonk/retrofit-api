package kot.gin.retrofit.exhentai.enums

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 画廊的展示模式
 * @author Gin
 * @since 2025/2/13 00:53
 */
enum class GalleryMode(val text: String, val value: String) : PValue {
    /**
     * 最小化
     */
    Minimal("Minimal", "m"),

    /**
     *最小化 + 关注标签
     */
    MinimalPlus("Minimal+", "p"),

    /**
     * 紧凑 + 标签
     */
    Compact("Compact", "l"),

    /**
     * 扩展
     */
    Extended("Extended", "e"),

    /**
     * 缩略图
     * @constructor
     */
    Thumbnail("Thumbnail", "t"),

    ;

    override fun parameterValue(): String? = "dm_$value"

    companion object {
        fun find(text: String): GalleryMode? = entries.firstOrNull { it.text == text }
    }

}