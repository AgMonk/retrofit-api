package kot.gin.retrofit.pixiv.response.work.novel

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.enums.AiType
import kot.gin.retrofit.pixiv.response.enums.XRestrict
import kot.gin.retrofit.pixiv.response.work.work.WorkSeries

/**
 * 小说系列
 * @author BX-Gin
 * @since 2025/2/10 13:15
 */
@Suppress("MemberVisibilityCanBePrivate")
class NovelSeries : WorkSeries() {
    var aiType = AiType.RAW
    var language = ""
    var shareText = ""
    var cover = Cover()
    var displaySeriesContentCount = 0
    var genreId = 0
    var tags = listOf<String>()
    var hasGlossary = false

    @set:JsonAlias("isConcluded")
    var concluded = false

    @set:JsonAlias("isOriginal")
    var original = false

    @set:JsonAlias("xRestrict")
    var xRestrict = XRestrict.SAFE

    var useWordCount = false
    var publishedReadingTime = 0
    var publishedTotalCharacterCount = 0
    var publishedTotalWordCount = 0
    var publishedContentCount = 0

    var userName = ""
    var profileImageUrl = ""

    var coverSettingData: UnknownField = null
    var extraData: UnknownField = null
    var firstEpisode: UnknownField = null
    var watchCount: UnknownField = null
    var maxXRestrict: UnknownField = null

    var createdTimestamp by Zdt()
    var lastPublishedContentTimestamp by Zdt()
    var updatedTimestamp by Zdt()


    companion object {
        class Urls {
            @set:JsonAlias("1200x1200")
            var x1200 = ""

            @set:JsonAlias("128x128")
            var x128 = ""

            @set:JsonAlias("240mw")
            var mw240 = ""

            @set:JsonAlias("480mw")
            var mw480 = ""

            var original = ""
        }

        class Cover {
            var urls = Urls()
        }
    }
}