package kot.gin.retrofit.fanbox

import kot.gin.retrofit.fanbox.response.FanboxResponse
import retrofit2.Call

/**
 * @author BX-Gin
 * @since 2025/2/17 13:58
 */
fun main() {
    println("Hello World!")
}
typealias UnknownField = Any?

typealias FanboxCall<T> = Call<FanboxResponse<T>>