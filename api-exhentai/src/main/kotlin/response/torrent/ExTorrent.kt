package kot.gin.retrofit.exhentai.response.torrent

import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.exhentai.parseExDate
import kot.gin.retrofit.exhentai.response.size.FileSize
import org.jsoup.nodes.Element
import org.jsoup.nodes.TextNode

/**
 * 种子
 * @author BX-Gin
 * @since 2025/2/26 15:18
 * @property createdDateTime 创建时间
 * @property size 大小
 * @property uploader 上传者
 * @property expired 是否过时（指种子的上传时间与画廊更新时间对比）
 * @property downloads 完成数
 * @property seeds 种子数
 * @property peers 正在下载数
 */
class ExTorrent() {
    var createdDateTime by Zdt()
    var size: FileSize? = null
    var seeds = 0
    var peers = 0
    var downloads = 0
    var uploader = ""
    var expired = false
    var filename = ""
    var url = ""
    var href = ""

    constructor(element: Element) : this() {
        element.selectFirst("a[onclick]")?.let { e ->
            this.url = PATTERN.matcher(e.attr("onclick")).let {
                it.find()
                it.group(1)
            }
            this.href = e.attr("href")
            this.filename = e.text()
        }

        element.getElementsByTag("span").forEach {
            val text = (it.nextSibling() as? TextNode)?.text()?.trim()
            when (it.text()) {
                "Size:" -> size = FileSize.parse(text ?: "")
                "Seeds:" -> seeds = text?.toIntOrNull() ?: 0
                "Peers:" -> peers = text?.toIntOrNull() ?: 0
                "Downloads:" -> downloads = text?.toIntOrNull() ?: 0
                "Uploader:" -> uploader = text ?: ""
                "Posted:" -> {
                    createdDateTime = it.nextElementSibling()?.text()?.parseExDate()
                    expired = it.nextElementSibling()?.attr("style") == "color:red"
                }
            }
        }
    }

    companion object {
        private val PATTERN = "document.location='(.+?)'".toPattern()
    }
}