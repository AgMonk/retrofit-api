package kot.gin.retrofit.exhentai.response.gallery

import com.fasterxml.jackson.annotation.JsonIgnore
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.exhentai.enums.GalleryType
import kot.gin.retrofit.exhentai.enums.GalleryVisible
import kot.gin.retrofit.exhentai.parseExDate
import kot.gin.retrofit.exhentai.response.comment.ExGalleryComment
import kot.gin.retrofit.exhentai.response.image.ExImageThumbnail
import kot.gin.retrofit.exhentai.response.size.FileSize
import okhttp3.ResponseBody
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import java.io.File
import java.net.URLDecoder
import java.util.regex.Pattern

/**
 * 画廊详情
 * @author BX-Gin
 * @since 2025/2/13 17:21
 * @property cover 封面图
 * @property title 标题
 * @property titleJ 日文标题
 * @property uploader 上传者
 * @property size 文件总大小
 * @property language 语言
 * @property type 画廊类型
 * @property visible 是否可见
 * @property count 文件总数
 * @property favCount 被收藏次数
 * @property createdDateTime 发布时间
 * @property versions 画廊版本
 * @property document Document?
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExGalleryDetail() {
    var uri = ExGalleryUri()
    var cover = ""
    var title = ""
    var titleJ: String? = null
    var favFolderName: String? = null
    var uploader = ""
    lateinit var size: FileSize
    var language = ""
    var type = GalleryType.DOUJINSHI
    var visible: GalleryVisible? = null
    var moreComments = false
    var count = 0
    var favCount = 0
    var torrentCount = 0
    var ratingCount = 0
    var ratingAverage = 0.0
    var maxPage = 1

    var createdDateTime by Zdt()

    var parent: ExGalleryUri? = null
    var versions: List<ExGalleryVersion>? = null
    var tags: List<ExGalleryTag>? = null
    var thumbnails = listOf<ExImageThumbnail>()
    var comments = listOf<ExGalleryComment>()

    var apiUid = 0
    var apiKey = ""

    @JsonIgnore
    var document: Document? = null

    constructor(file: File) : this(file.readText())
    constructor(html: String) : this(Jsoup.parse(html))
    constructor(document: Document) : this() {
        this.document = document
        document.getElementsByTag("script").forEach { e ->
            val text = e.toString()
            apiUid = PATTERN_API_UID.matcher(text).takeIf { it.find() }?.group(1)?.toInt() ?: apiUid
            apiKey = PATTERN_API_KEY.matcher(text).takeIf { it.find() }?.group(1) ?: apiKey

            val gid = PATTERN_GID.matcher(text).takeIf { it.find() }?.group(1)?.toInt()
            val token = PATTERN_TOKEN.matcher(text).takeIf { it.find() }?.group(1)

            uri = if (gid != null && token != null) ExGalleryUri().apply {
                this.gid = gid
                this.token = token
            } else uri
        }

        cover = document.selectFirst("#gd1 div[style]")?.let { findUrlFromStyle(it) } ?: ""
        title = document.getElementById("gn")?.text() ?: ""
        titleJ = document.getElementById("gj")?.text() ?: ""
        type = document.getElementById("gdc")?.text()?.let { GalleryType.find(it) } ?: type
        uploader = document.getElementById("gdn")?.text() ?: ""
        ratingCount = document.getElementById("rating_count")?.text()?.toIntOrNull() ?: ratingCount
        ratingAverage = document.getElementById("rating_label")?.text()?.split(" ")?.get(1)?.toDoubleOrNull() ?: ratingAverage
        favFolderName = document.selectFirst("#fav>div[title]")?.attr("title")
        maxPage = document.select(".ptt a").mapNotNull { it.text().toIntOrNull() }.max()
        moreComments = document.getElementById("chd")?.text()?.contains("more comment") == true
        versions = document.select("#gnd a[href]").map { e -> ExGalleryVersion(e) }

        document.select("#gdd tr").forEach { tr ->
            val field = tr.children().getOrNull(0)?.text() ?: ""
            val value = tr.children().getOrNull(1)?.text() ?: ""
            when (field) {
                "Posted:" -> createdDateTime = value.parseExDate()
                "Visible:" -> visible = GalleryVisible.find(value)
                "Language:" -> language = value
                "Length:" -> count = value.split(" ")[0].toInt()
                "Favorited:" -> favCount = value.split(" ")[0].toInt()
                "File Size:" -> size = FileSize.parse(value)!!
                "Parent:" -> parent = tr.selectFirst("a[href]")?.attr("href")?.let { ExGalleryUri(it) }
            }
        }
        tags = document.select("#taglist a[href]").map { e ->
            ExGalleryTag().also {
                it.name = e.text()
                it.fullName = e.attr("href").split("/").last().let { t -> URLDecoder.decode(t, "utf-8") }
            }
        }

        thumbnails = document.select("#gdt>a[href]").map { ExImageThumbnail(it) }
        comments = document.select("#cdiv .c1").map { ExGalleryComment(it) }

        torrentCount = document.getElementById("gd5")?.children()
            ?.firstNotNullOf { e -> PATTERN_TORRENT_DOWNLOAD.matcher(e.text()).takeIf { it.find() }?.group(1)?.toInt() } ?: torrentCount
    }

    object Converter : retrofit2.Converter<ResponseBody, ExGalleryDetail> {
        override fun convert(responseBody: ResponseBody): ExGalleryDetail {
            val html = responseBody.string()
            try {
                return ExGalleryDetail(html)
            } catch (e: Exception) {
                System.err.println("=".repeat(10)+" 解析失败 "+"=".repeat(10))
                System.err.println(html)
                System.err.println("=".repeat(10)+" 解析失败 "+"=".repeat(10))
                throw e
            }
        }
    }

    companion object {
        private val PATTERN_API_UID = Pattern.compile("apiuid = (\\d+)")
        private val PATTERN_GID = Pattern.compile("gid = (\\d+)")
        private val PATTERN_TOKEN = Pattern.compile("token = \"(.+)\"")
        private val PATTERN_API_KEY = Pattern.compile("apikey = \"(.+)\"")
        private val PATTERN_URL = Pattern.compile("url\\((.+)\\)")
        private val PATTERN_TORRENT_DOWNLOAD = Pattern.compile("Torrent Download \\((\\d+)\\)")
        fun findUrlFromStyle(element: Element) = element.attribute("style")?.value?.let { PATTERN_URL.matcher(it) }?.takeIf { it.find() }?.group(1)

    }
}