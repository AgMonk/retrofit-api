package kot.gin.retrofit.exhentai.response.image

import com.fasterxml.jackson.annotation.JsonIgnore
import org.jsoup.nodes.Element
import java.util.regex.Pattern

/**
 * 图片缩略图
 * @author BX-Gin
 * @since 2025/2/13 17:23
 * @property index 页码
 * @property filename 文件名
 * @property uri 链接
 * @property style 样式
 * @property width 宽度
 * @property height 高度
 * @property thumbnail 缩略图链接(可能变化), 新画廊同一页的图片缩略图共用同一个地址，从其中不同位置截取显示，旧画廊则张缩略图独立一张图片
 * @property offsetX 缩略图偏移量x
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExImageThumbnail() {
    var uri = ExImagePreviewUri("https://exhentai.org/")
    var index = 0
    var filename = ""
    var width = 0
    var height = 0
    var thumbnail = ""
    var offsetX = 0

    @JsonIgnore
    var style = ""


    constructor(element: Element) : this() {
        uri = ExImagePreviewUri(element.attr("href"))

        element.children().getOrNull(0)?.also { div ->
            val title = div.attr("title")
            PATTERN_TITLE.matcher(title).takeIf { it.find() }?.also {
                index = it.group(1).toInt()
                filename = it.group(2)
            }

            style = div.attr("style")

            PATTERN_STYLE.matcher(style).takeIf { it.find() }?.also {
                width = it.group(1).toInt()
                height = it.group(2).toInt()
                thumbnail = it.group(3)
                offsetX = it.group(4).toInt()
            }
        }
    }

    companion object {
        private val PATTERN_TITLE = Pattern.compile("Page (\\d+): (.+)")
        private val PATTERN_STYLE = Pattern.compile("width:(\\d+)px;height:(\\d+)px;background:transparent url\\((.+)\\) -*(\\d+)")
    }
}