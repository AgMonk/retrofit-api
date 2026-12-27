package kot.gin.retrofit.common.retrofit.interceptor

import kot.gin.retrofit.common.retrofit.annotation.Join
import okhttp3.Interceptor
import okhttp3.Response
import retrofit2.Invocation
import retrofit2.http.Query

/**
 * 适配[Join]的拦截器
 * - 修改集合类的形参的实现方式, 当同时存在 [Query] 和 [Join] 注解时，将移除 [Query] 指定的所有同名字段，并将其值使用 [Join] 指定的分隔符连接后传入
 * @author BX-Gin
 * @since 2025/2/5 12:17
 */
class JoinInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        // 获取retrofit创建Request时在tag中保存的被调用的方法, 如果没获取到则直接返回
        val method = request.tag(Invocation::class.java)?.method() ?: return chain.proceed(request)

        val newBuilder = request.url.newBuilder()
        // 筛选出有 join注解的形参
        for (parameter in method.parameters) {
            // 参数key
            val key = (parameter.annotations.find { it is Query } as Query?)?.value
            // 分隔符
            val separator =
                (parameter.annotations.find { it is Join } as Join?)?.value
            // 两个注解同时存在时，替换原参数
            if (key != null && separator != null) {
                newBuilder.removeAllQueryParameters(key)
                request.url.queryParameterValues(key)
                    .filter { !it.isNullOrEmpty() }
                    .joinToString(separator)
                    .takeIf { it.isNotEmpty() }
                    ?.apply { newBuilder.addQueryParameter(key, this) }
            }
        }

        return chain.proceed(request.newBuilder().url(newBuilder.build()).build())
    }
}
