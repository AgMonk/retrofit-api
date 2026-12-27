package kot.gin.retrofit.exhentai.enums

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 收藏夹中画廊的排序方式
 * @author Gin
 * @since 2025/2/13 00:53
 */
enum class GalleryOrder(val text: String, val value: String) : PValue {
    /**
     * 发布时间
     */
    PublishedTime("Published Time", "p"),

    /**
     * 收藏时间
     */
    FavoritedTime("Favorited Time", "f"),

    ;

    override fun parameterValue(): String? = "fs_$value"

    companion object {
        fun find(text: String): GalleryOrder? = entries.firstOrNull { it.text == text }
    }

}