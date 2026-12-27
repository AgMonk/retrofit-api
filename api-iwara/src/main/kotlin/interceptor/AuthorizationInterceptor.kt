package kot.gin.retrofit.iwara.interceptor

import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.iwara.enums.TokenType
import kot.gin.retrofit.iwara.exception.TokenExpiredException
import kot.gin.retrofit.iwara.response.IwaraToken
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * 授权拦截器类，用于在HTTP请求中添加授权令牌
 * 可以处理登录和刷新令牌的特殊情况
 *
 * @author BX-Gin
 * @since 2025/2/17 15:49
 *
 * @param refreshToken 初始的刷新令牌，默认为空
 */
class AuthorizationInterceptor(refreshToken: String? = null) : Interceptor {
    private var refreshToken = IwaraToken()
    private var accessToken = IwaraToken()

    init {
        if (refreshToken != null) this.refreshToken = IwaraToken(refreshToken)
    }

    /**
     * 拦截方法，用于处理HTTP请求并添加适当的授权令牌
     *
     * @param chain 请求拦截链，用于访问和继续处理请求
     * @return 处理后的HTTP响应
     */
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        // 根据请求路径决定是否添加授权令牌
        val newRequest = when (request.url.encodedPath) {
            "/user/login" -> request // 登录请求，不添加令牌
            "/user/token" -> request.addToken(refreshToken)// 刷新令牌请求，添加刷新令牌
            else -> request.addToken(accessToken) // 其他请求，添加访问令牌
        }.newBuilder()
            .addHeader("origin", HOST)
            .addHeader("referer", HOST + "/")
            .build()

        val response = chain.proceed(newRequest)

        // 根据请求路径处理响应
        when (request.url.encodedPath) {
            "/user/login", "/user/token" -> {
                if (response.isSuccessful) {
                    // 解析响应体以获取新的授权令牌
                    val objectMapper = JacksonUtils.defaultMapper()
                    response.body.use {
                        val bodyString = it.string()
                        val iwaraToken = objectMapper.readValue(bodyString, IwaraToken::class.java)

                        // 根据令牌类型更新访问令牌或刷新令牌
                        when (iwaraToken.type) {
                            TokenType.ACCESS_TOKEN -> this.accessToken = iwaraToken
                            TokenType.REFRESH_TOKEN -> this.refreshToken = iwaraToken
                        }

                        // 重建响应体并返回
                        return response.newBuilder().body(bodyString.toResponseBody()).build()
                    }
                }
                // 如果响应状态不是200，继续处理原始请求
                return response
            }

            else -> {
                return response
            }
        }
    }


    /**
     * 伴生对象，用于定义类级别的常量
     */
    companion object {
        const val HOST = "https://www.iwara.tv"

        private fun Request.addToken(token: IwaraToken): Request {
            if (token.token!="" && token.isExpired) throw TokenExpiredException(token.type)
            return newBuilder().header("authorization", "Bearer $token").build()
        }

    }
}
