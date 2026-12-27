package kot.gin.retrofit.interceptor

import com.fasterxml.jackson.core.type.TypeReference
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.response.base.GF2Res
import kot.gin.retrofit.response.login.LoginResult
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * 授权拦截器类，用于在HTTP请求中添加授权令牌, 也从响应中获取新的授权令牌
 * @author hjg71
 * @since 2026/4/9 16:03
 */
class AuthorizationInterceptor(var token: String? = null) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .header("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36")
            .build()
        val uri = request.url.encodedPath
        // 是否为登录相关请求
        val isLoginRequest = uri.startsWith("/login")

        // 添加授权令牌
        val newRequest = if (token.isNullOrEmpty() || isLoginRequest) request
        else request.newBuilder()
            .header("Authorization", token!!)
            .build()

        val response = chain.proceed(newRequest)

        // 常规请求 直接返回
        return if (!isLoginRequest || !response.isSuccessful) response
        // 登录请求，尝试获取新授权令牌
        else response.body.use {
            val bodyString = it.string()
            // 解析响应体以获取新的授权令牌
            val objectMapper = JacksonUtils.defaultMapper()
            val res = objectMapper.readValue(
                bodyString,
                object : TypeReference<GF2Res<LoginResult.P>>() {})
            // 更新授权令牌
            token = res.data?.account?.token
            // 重建响应体并返回
            return response.newBuilder().body(bodyString.toResponseBody()).build()
        }
    }
}