package kot.gin.retrofit.exhentai.response.gallery

import com.fasterxml.jackson.annotation.JsonIgnore
import okhttp3.ResponseBody
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.io.File
import java.util.regex.Pattern

/**
 * 画廊的收藏状态
 * @author BX-Gin
 * @since 2025/2/14 15:58
 * @property title 画廊名称
 * @property note 备注
 * @property folders 收藏夹名称
 * @property checked 当前选中的收藏夹序号
 * @property noteUsed 备注已使用
 * @property noteMax 备注上限
 * @property document Document?
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExGalleryFavorite() {
    var title = ""
    var note = ""
    var folders = listOf<String>()
    var checked: Int? = null
    var noteUsed: Int? = null
    var noteMax: Int? = null

    @JsonIgnore
    var document: Document? = null

    constructor(file: File) : this(file.readText())
    constructor(html: String) : this(Jsoup.parse(html))
    constructor(document: Document) : this() {
        this.document = document

        title = document.selectFirst(".stuffbox>div")?.text() ?: title

        folders = document.select(".nosel>div").mapNotNull {
            val input = it.selectFirst("input")
            val index = input?.`val`()?.toIntOrNull() ?: return@mapNotNull null
            if (input.attribute("checked") != null) this.checked = index
            it.text()
        }
        note = document.selectFirst("[name='favnot']")?.text() ?: ""

        PATTERN_NOTE.matcher(document.toString()).takeIf { it.find() }?.also {
            noteUsed = it.group(1)?.toIntOrNull()
            noteMax = it.group(2)?.toIntOrNull()
        }
    }

    object Converter : retrofit2.Converter<ResponseBody, ExGalleryFavorite> {
        override fun convert(responseBody: ResponseBody): ExGalleryFavorite = ExGalleryFavorite(responseBody.string())
    }

    companion object {
        private val PATTERN_NOTE = Pattern.compile("(\\d+) / (\\d+) favorite note slots used")
    }
}