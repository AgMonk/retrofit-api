package kot.gin.retrofit.common.retrofit.interceptor

import okhttp3.HttpUrl
import okhttp3.Request
import okhttp3.Response
import java.lang.reflect.Method

class DebugLogInterceptor : AbstractLogInterceptor() {
    override fun onBefore(method: Method?, url: HttpUrl, request: Request) {
        method?.apply { println("[DEBUG] 执行方法: $declaringClass -> $name") }
        println("[DEBUG] ${request.method} 请求开始 ${url.encodedPath}")
        url.queryParameterNames.forEach { k ->
            println("[DEBUG] param: $k -> ${url.queryParameterValues(k)}")
        }
        request.headers.forEach {( k, v )->
            println("[DEBUG] header: $k -> $v")
        }
        println("[DEBUG] url: $url")
    }

    override fun onAfter(method: Method?, url: HttpUrl, request: Request, response: Response, timeCost: Long) {
        println("[DEBUG] ${request.method} 请求结束 ${url.encodedPath}, 耗时: $timeCost ms, code: ${response.code}")
    }
}