package kot.gin.retrofit.exhentai.response.gallery

import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.exhentai.parseExDate
import org.jsoup.nodes.Element
import org.jsoup.nodes.TextNode

/**
 * 画廊版本
 * @author BX-Gin
 * @since 2025/2/14 16:53
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExGalleryVersion() {
    var title = ""
    var uri = ExGalleryUri()

    var createdDateTime by Zdt()

    constructor(e: Element) : this() {
        title = e.text()
        uri = ExGalleryUri(e.attr("href"))
        (e.nextSibling() as? TextNode)?.text()?.replace(", added ", "")?.also {
            createdDateTime = it.parseExDate()
        }
    }
}