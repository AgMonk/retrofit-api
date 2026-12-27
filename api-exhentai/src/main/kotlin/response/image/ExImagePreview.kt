package kot.gin.retrofit.exhentai.response.image

import com.fasterxml.jackson.annotation.JsonIgnore
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryUri
import kot.gin.retrofit.exhentai.response.size.FileSize
import kot.gin.retrofit.exhentai.response.size.ImageSize
import okhttp3.ResponseBody
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.io.File

/**
 * 图片预览
 * @author BX-Gin
 * @since 2025/2/14 10:33
 * @property title 标题
 * @property filename 文件名
 * @property previewFileSize 文件大小
 * @property previewImageSize 图片尺寸
 * @property previewUrl 重采样图片地址(会不定期变化)
 * @property page 当前页码
 * @property totalPage 总页数
 * @property prev 上一页导航
 * @property next 下一页导航
 * @property gallery 所属画廊
 * @property originalFileSize 原图文件大小
 * @property originalImageSize 原图图片尺寸
 * @property originalUrl 原图地址(会不定期变化)
 * @property document Document?
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExImagePreview() {
    var title = ""
    var filename = ""
    var page = 0
    var totalPage = 0

    var prev: ExImagePreviewUri? = null
    var next: ExImagePreviewUri? = null
    var gallery: ExGalleryUri? = null

    var previewFileSize: FileSize? = null
    var previewImageSize: ImageSize? = null
    var previewUrl = ""

    var originalFileSize: FileSize? = null
    var originalImageSize: ImageSize? = null
    var originalUrl = ""

    @JsonIgnore
    var document: Document? = null

    constructor(file: File) : this(file.readText())
    constructor(html: String) : this(Jsoup.parse(html))
    constructor(document: Document) : this() {
        this.document = document

        this.title = document.selectFirst("h1")?.text() ?: ""
        this.previewUrl = document.selectFirst("#i3 img")?.attr("src") ?: ""
        this.prev = document.getElementById("prev")?.attr("href")?.let { ExImagePreviewUri(it) }
        this.next = document.getElementById("next")?.attr("href")?.let { ExImagePreviewUri(it) }

        gallery = document.selectFirst("#i5 a")?.attr("href")?.let { ExGalleryUri(it) }

        document.selectFirst(".sn div")?.text()?.also { text ->
            val split = text.split("/")
            this.page = split[0].trim().toInt()
            this.totalPage = split[1].trim().toInt()
        }

        document.selectFirst("#i2 div:last-child")?.text()?.split(" :: ")?.also { arr ->
            this.previewFileSize = FileSize.parse(arr[2])
            this.previewImageSize = ImageSize.parse(arr[1])
            this.filename = arr[0]
        }

        document.selectFirst("#i6 div:last-child a")?.also {
            originalImageSize = ImageSize.parse(it.text())
            originalFileSize = FileSize.parse(it.text())
            originalUrl = it.attr("href")

        }
    }


    object Converter : retrofit2.Converter<ResponseBody, ExImagePreview> {
        override fun convert(responseBody: ResponseBody): ExImagePreview = ExImagePreview(responseBody.string())
    }
}