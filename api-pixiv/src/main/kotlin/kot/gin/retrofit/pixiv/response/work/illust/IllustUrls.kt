package kot.gin.retrofit.pixiv.response.work.illust

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 图片的各版本缩略图或原图地址
 * @author Gin
 * @since 2025/2/9 01:37
 */
@Suppress("MemberVisibilityCanBePrivate")
class IllustUrls {
    var original: String? = null

    @set:JsonAlias("1200x1200")
    var regular: String? = null

    @set:JsonAlias("540x540")
    var small: String? = null

    @set:JsonAlias("360x360")
    var medium: String? = null

    @set:JsonAlias("250x250")
    var thumb: String? = null

    @set:JsonAlias("128x128", "thumb_mini")
    var thumbMini: String? = null

    @set:JsonAlias("48x48")
    var mini: String? = null

    @set:JsonAlias("240mw")
    var mw240: String? = null
}