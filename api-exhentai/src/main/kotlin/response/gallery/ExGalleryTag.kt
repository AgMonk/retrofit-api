package kot.gin.retrofit.exhentai.response.gallery

/**
 * @author Gin
 * @since 2025/2/13 01:33
 */
class ExGalleryTag {
    var name = ""
    var fullName = ""
    var watched = false
    val type
        get() = fullName.split(":")[0]
}
