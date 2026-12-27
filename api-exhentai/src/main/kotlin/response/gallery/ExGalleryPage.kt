package kot.gin.retrofit.exhentai.response.gallery

import com.fasterxml.jackson.annotation.JsonIgnore
import kot.gin.retrofit.exhentai.enums.GalleryMode
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.ResponseBody
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.io.File
import java.util.regex.Pattern

/**
 * 画廊分页数据
 * @author BX-Gin
 * @since 2025/2/12 16:24
 * @property data 画廊信息
 * @property prev 上一页参数
 * @property next 下一页参数
 * @property total 结果总数
 * @property filtered 过滤数量
 * @property mode 当前显示模式

 * @property document Document?
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
open class ExGalleryPage() {
    var data: List<ExGallery>? = null
    var prev: Int? = null
    var next: Int? = null
    var total: Int? = null
    var filtered: Int? = null
    var mode: GalleryMode? = null

    @JsonIgnore
    var document: Document? = null

    constructor(file: File) : this(file.readText())
    constructor(html: String) : this(Jsoup.parse(html))
    constructor(document: Document) : this() {
        this.document = document

        val galleryMode = document.select("option[selected]")
            .firstNotNullOfOrNull { GalleryMode.find(it.text()) }

        mode = galleryMode
        prev = document.getElementById("uprev")?.attr("href")?.toHttpUrlOrNull()?.queryParameter("prev")?.toIntOrNull()
        next = document.getElementById("unext")?.attr("href")?.toHttpUrlOrNull()?.queryParameter("next")?.toIntOrNull()

        document.selectFirst(".searchtext")?.text()?.replace(",", "")?.also { text ->
            total = PATTERN_RESULT_COUNT.matcher(text).takeIf { it.find() }?.group(1)?.toIntOrNull()
            filtered = PATTERN_FILTERED_COUNT.matcher(text).takeIf { it.find() }?.group(1)?.toIntOrNull()
        }

        // 解析画廊信息
        if (galleryMode != null) {
            data = if (galleryMode == GalleryMode.Thumbnail) {
                document.select("div.itg>div").mapNotNull { e -> ExGallery(e, galleryMode) }
            } else {
                document.select("table.itg tr").mapNotNull { e -> ExGallery(e, galleryMode) }
            }
        }

        prev = data?.maxOfOrNull { it.uri.gid } ?: prev
    }

    companion object {
        private val PATTERN_FILTERED_COUNT = Pattern.compile("Filtered (\\d+) galle")
        private val PATTERN_RESULT_COUNT = Pattern.compile("Found.+ (\\d+) results")
    }


    object Converter : retrofit2.Converter<ResponseBody, ExGalleryPage> {
        override fun convert(responseBody: ResponseBody): ExGalleryPage = ExGalleryPage(responseBody.string())
    }
}