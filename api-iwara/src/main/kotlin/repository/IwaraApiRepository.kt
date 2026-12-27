package kot.gin.retrofit.iwara.repository

import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.iwara.api.CommentApi
import kot.gin.retrofit.iwara.api.UserApi
import kot.gin.retrofit.iwara.api.VideoApi
import kot.gin.retrofit.iwara.interceptor.AuthorizationInterceptor
import kot.gin.retrofit.iwara.response.IwaraToken
import okhttp3.OkHttpClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * @author BX-Gin
 * @since 2025/2/17 15:51
 */
class IwaraApiRepository(
    refreshToken: String? = null,
    client: OkHttpClient = defaultClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = HOST,
        client = client.newBuilder()
            .addInterceptor(AuthorizationInterceptor(refreshToken))
            .build(),
        logInterceptor = logInterceptor,
    ).build()
) {
    val userApi = create(UserApi::class.java)
    val videoApi = create(VideoApi::class.java)
    val commentApi = create(CommentApi::class.java)

    init {
        // 如果提供了refreshToken 创建后直接获取一次accessToken
        if (refreshToken != null) userApi.accessToken().enqueue(object : Callback<IwaraToken> {
            override fun onResponse(
                call: Call<IwaraToken?>,
                response: Response<IwaraToken?>,
            ) {
                println("[DEBUG] Iwara 访问令牌更新成功, token: ${response.body()?.token?.substring(0, 8)}")
            }

            override fun onFailure(call: Call<IwaraToken?>, t: Throwable) {
                println("[WARN] Iwara 访问令牌更新失败, error: ${t.message}")
                t.printStackTrace()
            }
        })
    }

    companion object {
        const val HOST = "https://api.iwara.tv"
    }
}