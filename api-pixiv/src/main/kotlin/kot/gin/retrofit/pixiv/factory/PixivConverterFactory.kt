package kot.gin.retrofit.pixiv.factory

import kot.gin.retrofit.pixiv.response.bookmark.tag.BookmarkTags
import kot.gin.retrofit.pixiv.response.setting.AccountSetting
import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import java.lang.reflect.Type

/**
 * 响应转换器
 * @author BX-Gin
 * @since 2025/2/6 12:52
 */
class PixivConverterFactory : Converter.Factory() {
    override fun responseBodyConverter(
        type: Type,
        annotations: Array<out Annotation>,
        retrofit: Retrofit
    ): Converter<ResponseBody, *>? {
        return when (type) {
            BookmarkTags::class.java -> BookmarkTags.Converter
            AccountSetting::class.java -> AccountSetting.Converter

            else -> super.responseBodyConverter(type, annotations, retrofit)
        }
    }
}