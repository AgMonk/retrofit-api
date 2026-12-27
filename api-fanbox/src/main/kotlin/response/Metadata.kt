package kot.gin.retrofit.fanbox.response

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.fanbox.UnknownField
import okhttp3.ResponseBody
import org.jsoup.Jsoup

/**
 * @author BX-Gin
 * @since 2025/2/17 14:53
 */
class Metadata {
    var csrfToken = ""
    var wwwUrl = ""
    var apiUrl = ""
    var context: UnknownField = null
    var urlContext: UnknownField = null
    var toggles = listOf<String>()
    var recaptchaEnterpriseScoreSiteKey = ""

    @set: JsonAlias("isCvsChargeIncreaseEnabled")
    var cvsChargeIncreaseEnabled = false

    object Converter : retrofit2.Converter<ResponseBody, Metadata> {
        override fun convert(responseBody: ResponseBody): Metadata? {
            val document = Jsoup.parse(responseBody.string())
            val content = document.getElementById("metadata")?.attribute("content")?.value
            return JacksonUtils.defaultMapper().readValue(content, Metadata::class.java)
        }
    }
}