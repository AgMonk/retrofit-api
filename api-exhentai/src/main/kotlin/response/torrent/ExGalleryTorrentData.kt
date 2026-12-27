package kot.gin.retrofit.exhentai.response.torrent

import okhttp3.ResponseBody
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.io.File

/**
 * 画廊种子信息
 * @author BX-Gin
 * @since 2025/2/26 15:05
 * @property title 画廊标题
 */
class ExGalleryTorrentData() {
    var title = ""
    var torrents = listOf<ExTorrent>()

    constructor(file: File) : this(file.readText())
    constructor(html: String) : this(Jsoup.parse(html))
    constructor(document: Document) : this() {
        this.title = document.getElementsByTag("h1").getOrNull(0)?.text() ?: title
        this.torrents = document.select("form:not([enctype])").map { ExTorrent(it) }
    }

    object Converter : retrofit2.Converter<ResponseBody, ExGalleryTorrentData> {
        override fun convert(responseBody: ResponseBody): ExGalleryTorrentData = ExGalleryTorrentData(responseBody.string())
    }
}