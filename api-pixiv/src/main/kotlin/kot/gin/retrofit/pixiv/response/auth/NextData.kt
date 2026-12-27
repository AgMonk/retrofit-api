package kot.gin.retrofit.pixiv.response.auth

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import org.jsoup.Jsoup

/**
 * 从Html网页中获取 __NEXT_DATA__ 数据，并从中解析出token。
 */
class NextData {
    var props: Props? = null

    val token get() = props?.pageProps?.preloadedState?.api?.token

    companion object {
        val objectMapper: ObjectMapper = ObjectMapper().disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
        fun parse(jsonString: String): NextData? = objectMapper.readValue(jsonString, NextData::class.java)
        fun parseFromHtml(html: String): NextData? {
            val doc = Jsoup.parse(html)
            val nextDataElement = doc.getElementById("__NEXT_DATA__")
            if (nextDataElement != null) {
                val nextDataJson = nextDataElement.html()
                return parse(nextDataJson)
            }
            return null
        }
    }
}

class Props {
    var pageProps: PageProps? = null

}

class PageProps {
    var serverSerializedPreloadedState: String = ""
    val preloadedState: PreloadedState?
        get() = NextData.objectMapper.readValue(serverSerializedPreloadedState, PreloadedState::class.java)
}

class PreloadedState {
    var api = Api()
}

class Api {
    var token: String = ""
}
