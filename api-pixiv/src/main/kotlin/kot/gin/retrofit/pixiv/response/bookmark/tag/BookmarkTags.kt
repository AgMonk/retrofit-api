package kot.gin.retrofit.pixiv.response.bookmark.tag

import okhttp3.ResponseBody
import org.jsoup.Jsoup

/**
 * 收藏作品已使用的收藏标签
 * @author BX-Gin
 * @since 2025/2/6 12:54
 */
data class BookmarkTags(val tags: List<String>) {
    /**
     * 转换器
     */
    object Converter : retrofit2.Converter<ResponseBody, BookmarkTags> {
        override fun convert(responseBody: ResponseBody): BookmarkTags? {
            // 解析HTML代码
            val document = Jsoup.parse(responseBody.string())
            // 查找input框
            val input = document.getElementById("input_tag")
            // 解析input的value属性
            return input?.`val`()
                ?.takeIf { it.isNotEmpty() }
                ?.split(" ")
                ?.filter { it.isNotEmpty() }
                ?.let { BookmarkTags(it) }
        }
    }
}
