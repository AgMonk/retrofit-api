package kot.gin.retrofit.pixiv

import kot.gin.retrofit.pixiv.response.PixivResponse
import kot.gin.retrofit.pixiv.response.auth.NextData
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import retrofit2.Call
import java.io.File
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * @author BX-Gin
 * @since 2025/2/5 16:12
 */
fun main() {
    println("Hello World!")

    val file = File("runtime", "pixiv-index-next-data.json")
    val nextData = NextData.parse(file.readText())

    println(nextData?.token)
}

// ZonedDateTime 输出时间格式
const val OUTPUT_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss"

// 无秒的时间格式，通常用于解析时间字符串。
const val PARSE_TIME_FORMAT = "yyyy-MM-dd HH:mm"

/**
 * 将LocalDateTime转换为ZonedDateTime，考虑时区差异。
 * @param at ZoneId参数，指定转换时区，默认为"Asia/Tokyo"。选择东京时区作为默认值是因为它通常用作一个不变的时区参考点。
 * @return 返回一个ZonedDateTime对象，该对象与原始LocalDateTime在同一瞬间，但位于系统默认时区。
 */
fun LocalDateTime.toZonedDateTime(at: ZoneId = ZoneId.of("Asia/Tokyo")): ZonedDateTime =
    this.atZone(at).withZoneSameInstant(ZoneId.systemDefault())

/**
 * 构造一个MultipartBody对象，用于上传文件。
 * @receiver File
 * @param field String
 * @return MultipartBody
 */
fun File.toMultipartBody(field: String) = MultipartBody.Builder()
    .setType(MultipartBody.FORM)
    .addFormDataPart(field, this.name, asImageRequestBody())
    .build()

/**
 * 将文件转换为contentType为图片的RequestBody。
 * @receiver File
 * @return RequestBody
 */
fun File.asImageRequestBody() = asRequestBody("image/${name.split(".").last()}".toMediaTypeOrNull())

/**
 * 未知类型
 */
typealias UnknownField = Any?

typealias PixivCall<T> = Call<PixivResponse<T>>