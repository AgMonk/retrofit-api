package kot.gin.retrofit.exhentai.enums

/**
 * @author BX-Gin
 * @since 2025/2/14 17:01
 */
enum class GalleryVisible(val value: String) {
    YES("Yes"),
    REPLACED("No (Replaced)"),
    EXPUNGED("No (Expunged)"),

    ;

    companion object {
        fun find(text: String): GalleryVisible? = entries.firstOrNull { it.value.equals(text, true) }
    }
}