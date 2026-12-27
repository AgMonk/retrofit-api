package kot.gin.retrofit.exhentai.repository

import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.exhentai.factory.ExHentaiConverterFactory
import okhttp3.OkHttpClient

/**
 * @author BX-Gin
 * @since 2025/2/12 15:10
 */
class EHentaiApiRepository(
    client: OkHttpClient = defaultClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = HOST,
        client = client,
        logInterceptor = logInterceptor,
        factory = ExHentaiConverterFactory()
    ).build()
) {

    companion object {
        const val HOST = "https://e-hentai.org"
    }
}