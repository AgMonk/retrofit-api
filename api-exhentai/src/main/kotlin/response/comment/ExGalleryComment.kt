package kot.gin.retrofit.exhentai.response.comment

import kot.gin.retrofit.common.retrofit.utils.Zdt
import org.jsoup.nodes.Element
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.*
import java.util.regex.Pattern

/**
 * 画廊评论区发言
 * @author Gin
 * @since 2025/2/14 00:59
 */
class ExGalleryComment() {
    var id = 0
    var author = ""
    var contentHtml = ""

    var timestamp by Zdt()
    val uploaderComment: Boolean
        get() = id == 0

    constructor(element: Element) : this() {
        author = element.selectFirst("a")?.text() ?: ""
        timestamp = element.selectFirst(".c3")?.text()
            ?.let { PATTERN_TIMESTAMP.matcher(it) }?.takeIf { it.find() }?.group(1)
            ?.let { LocalDateTime.parse(it, DATE_TIME_FORMATTER) }
            ?.atZone(ZoneId.of("GMT"))

        element.selectFirst(".c6")?.also { e ->
            contentHtml = e.html()
            id = e.id().split("_")[1].toInt()
        }

    }

    companion object {
        private val DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy, HH:mm", Locale.ENGLISH)
        private val PATTERN_TIMESTAMP = Pattern.compile("Posted on (.+?) by")
    }
}