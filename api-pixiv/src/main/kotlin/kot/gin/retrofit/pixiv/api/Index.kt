package kot.gin.retrofit.pixiv.api

import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.GET


/**
 * @author hjg71
 * @since 2026/6/17 09:12
 */
interface Index {
    /**
     * 访问首页，[kot.gin.retrofit.pixiv.interceptor.PixivCsrfTokenInterceptor] 会自动获取Token
     * @return Call<ResponseBody>
     */
    @GET("/")
    fun index(): Call<ResponseBody>
}