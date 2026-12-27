package kot.gin.retrofit.fanbox.factory

import kot.gin.retrofit.fanbox.response.Metadata
import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import java.lang.reflect.Type

/**
 * @author BX-Gin
 * @since 2025/2/17 14:56
 */
class FanboxConverterFactory : Converter.Factory() {

    override fun responseBodyConverter(type: Type, annotations: Array<out Annotation>, retrofit: Retrofit): Converter<ResponseBody, *>? {
        return when (type) {
            Metadata::class.java -> Metadata.Converter
            else -> super.responseBodyConverter(type, annotations, retrofit)
        }
    }
}