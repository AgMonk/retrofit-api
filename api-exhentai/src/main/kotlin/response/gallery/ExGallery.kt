package kot.gin.retrofit.exhentai.response.gallery

import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.exhentai.enums.GalleryMode
import kot.gin.retrofit.exhentai.enums.GalleryMode.*
import kot.gin.retrofit.exhentai.enums.GalleryType
import kot.gin.retrofit.exhentai.parseExDate
import okhttp3.HttpUrl.Companion.toHttpUrl
import org.jsoup.nodes.Element

/**
 * Ex画廊
 * @author BX-Gin
 * @since 2025/2/12 16:21
 * @property type 画廊类型
 * @property title 标题
 * @property count 包含图片数
 * @property thumbnail 封面快照
 * @property uploader 上传者 , [Thumbnail] 模式下为空
 * @property createdDateTime 创建时间
 * @property hasTorrents 是否有种子
 * @property tags 标签列表(含关注标签), 非关注标签仅当以下模式时有数据：  [Compact], [Extended]，关注标签仅在 [Minimal] 模式下无数据
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExGallery() {
    var uri = ExGalleryUri()
    var type = GalleryType.DOUJINSHI
    var title = ""
    var count = 0
    var thumbnail = ""
    var hasTorrents = false

    var createdDateTime by Zdt()

    var tags: List<ExGalleryTag>? = null
    var uploader: String? = null


    constructor(tr: Element, mode: GalleryMode) : this() {
        tr.selectFirst("img[title]")?.also {
            thumbnail = it.attribute("data-src")?.value ?: it.attr("src")
            title = it.attr("title")
        }
        type = tr.selectFirst(if (mode == Thumbnail) ".gl5t .ct2" else ".glcat")?.text()?.let { GalleryType.find(it) } ?: type


        tr.selectFirst("[onclick^='popUp']")?.also {
            val onclick = it.attribute("onclick")?.value

            uri = ExGalleryUri().apply {
                gid = it.id().split("_").getOrNull(1)?.toIntOrNull() ?: gid
                token = onclick?.substring(onclick.indexOf("'") + 1, onclick.lastIndexOf("'"))
                    ?.toHttpUrl()
                    ?.queryParameter("t")
                    ?: ""
            }

            createdDateTime = it.text().parseExDate()
        }
        count = tr.selectFirst(".ir")?.nextElementSibling()?.text()?.split(" ")?.get(0)?.toIntOrNull() ?: count

        tags = tr.select(".gt,.gtl").takeIf { it.isNotEmpty() }
            ?.map { e ->
                ExGalleryTag().also {
                    it.name = e.text()
                    it.fullName = e.attr("title")
                    it.watched = e.attr("style").contains("important")
                }
            }

        hasTorrents = tr.selectFirst(".gldown a") != null

        tr.selectFirst(".glhide")?.also {
            uploader = it.selectFirst("a")?.text() ?: ""
            count = it.children().last()?.text()?.split(" ")?.get(0)?.toIntOrNull() ?: count
        }
    }

}