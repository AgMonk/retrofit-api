package kot.gin.retrofit.exhentai.repository

import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.exhentai.api.ExGalleryApi
import kot.gin.retrofit.exhentai.api.ExPagerApi
import kot.gin.retrofit.exhentai.factory.ExHentaiConverterFactory
import kot.gin.retrofit.exhentai.interceptor.CookieInterceptor
import kot.gin.retrofit.exhentai.interceptor.ExCookie
import kot.gin.retrofit.exhentai.interceptor.IpBannedInterceptor
import okhttp3.OkHttpClient

/**
 * @author BX-Gin
 * @since 2025/2/12 15:10
 */
class ExHentaiApiRepository(
    exCookie: ExCookie,
    client: OkHttpClient = defaultClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = HOST,
        client = client.newBuilder()
            .addInterceptor(CookieInterceptor(exCookie))
            .addInterceptor(IpBannedInterceptor())
            .build(),
        logInterceptor = logInterceptor,
        factory = ExHentaiConverterFactory(),
    ).build()
) {
    val exPagerApi = create(ExPagerApi::class.java)
    val exGalleryApi = create(ExGalleryApi::class.java)

    companion object {
        const val HOST = "https://exhentai.org"
    }
}