package kot.gin.retrofit.exhentai.response.gallery

import kot.gin.retrofit.exhentai.enums.GalleryOrder
import kot.gin.retrofit.exhentai.response.favorite.FavFolder
import okhttp3.ResponseBody
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.io.File

/**
 * 收藏夹页面
 * @author BX-Gin
 * @since 2025/2/13 14:32
 * @property order 收藏夹：当前排序模式
 * @property favFolders 收藏夹列表
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExGalleryFavPage : ExGalleryPage {
    var order: GalleryOrder? = null
    var favFolders: List<FavFolder>? = null


    constructor() : super()
    constructor(file: File) : this(file.readText())
    constructor(html: String) : this(Jsoup.parse(html))
    constructor(document: Document) : super(document) {
        order = document.select("option[selected]").firstNotNullOfOrNull { GalleryOrder.find(it.text()) }
        favFolders = document.select(".nosel .fp").mapIndexedNotNull { index, e ->
            val count = e.children().getOrNull(0)?.text()?.toIntOrNull() ?: return@mapIndexedNotNull null
            val name = e.children()[2].text()
            FavFolder(index, name, count)
        }
    }

    object Converter : retrofit2.Converter<ResponseBody, ExGalleryFavPage> {
        override fun convert(responseBody: ResponseBody): ExGalleryFavPage = ExGalleryFavPage(responseBody.string())
    }
}