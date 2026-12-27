package kot.gin.retrofit.aria2

import kot.gin.retrofit.aria2.response.Aria2Response
import retrofit2.Call

/**
 * @author BX-Gin
 * @since 2025/2/19 14:02
 */
fun main() {
    println("Hello World!")
}


typealias Aria2Call<T> = Call<Aria2Response<T>>

typealias Aria2MultiCall<T> = Call<Aria2Response<List<List<T>>>>
