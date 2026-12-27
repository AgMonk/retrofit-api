package kot.gin.retrofit.pixiv.response.search

import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.TagTranslation
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail

/**
 * @author BX-Gin
 * @since 2025/2/8 17:23
 */
class SearchSuggestion {
    var myFavoriteTags: UnknownField = null
    var popularTags = PopularTags()
    var recommendByTags = PopularTags()
    var recommendTags = PopularTags()
    var tagTranslation = linkedMapOf<String, TagTranslation>()
    var thumbnails = listOf<IllustThumbnail>()
}