package kot.gin.retrofit.fanbox.api

import kot.gin.retrofit.fanbox.interceptor.RefererInterceptor
import kot.gin.retrofit.fanbox.response.Metadata
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Url

/**
 * @author BX-Gin
 * @since 2025/2/17 14:59
 */
interface MetadataApi {

    @GET
    fun get(@Url url: String = RefererInterceptor.HOST): Call<Metadata>
}