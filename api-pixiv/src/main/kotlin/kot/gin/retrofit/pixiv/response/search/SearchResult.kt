package kot.gin.retrofit.pixiv.response.search

import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.TagTranslation
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * 作品搜索结果
 * @author BX-Gin
 * @since 2025/2/8 16:59
 * @property extraData UnknownField
 * @property illustManga 绘画搜索结果
 * @property novel 小说搜索结果
 * @property relatedTags 相关标签
 * @property tagTranslation 标签翻译
 * @property zoneConfig UnknownField
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class SearchResult {
    var extraData: UnknownField = null
    var illust: PageData<IllustThumbnail>? = null
    var novel: PageData<NovelThumbnail>? = null
    var popular: UnknownField = null
    var relatedTags = listOf<String>()
    var tagTranslation: LinkedHashMap<String, TagTranslation>? = linkedMapOf()
    var zoneConfig: UnknownField = null

    companion object {
        class BookmarkRange {
            var min: Int? = null
            var max: Int? = null
        }

        class PageData<T> {
            var bookmarkRanges = listOf<BookmarkRange>()
            var data = listOf<T>()
            var lastPage = 0
            var total = 0
        }
    }
}