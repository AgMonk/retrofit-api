package kot.gin.retrofit.common.retrofit.service

import kot.gin.retrofit.common.retrofit.callback.FileDownloadCallback
import kot.gin.retrofit.common.retrofit.utils.StreamProgress.Companion.copyToWithProgress
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Streaming
import retrofit2.http.Url
import java.io.File

/**
 * 文件下载服务
 * @author BX-Gin
 * @since 2025/2/15 10:04
 */
interface FileDownloadService {
    /**
     * 文件下载
     * - 推荐使用 [FileDownloadCallback] 监听下载进度
     * @author BX-Gin
     * @since 2025/2/15 10:04
     * @param url String
     * @return Call<ResponseBody>
     */
    @GET
    @Streaming
    fun downloadFile(@Url url: String): Call<ResponseBody>


    companion object {
        private fun defaultRetrofit() = Retrofit.Builder().baseUrl("https://www.baidu.com").build()
        fun build(): FileDownloadService = defaultRetrofit().create(FileDownloadService::class.java)

        /**
         * 以本字符串为URL下载文件
         * @receiver String
         * @param retrofit Retrofit
         * @param callback FileDownloadCallback
         * @return Unit
         */
        @Suppress("MemberVisibilityCanBePrivate")
        fun String.downloadFile(callback: FileDownloadCallback, retrofit: Retrofit = defaultRetrofit()) =
            retrofit.create(FileDownloadService::class.java).downloadFile(this).enqueue(callback)

        /**
         * 使用示例
         * @return Unit
         */
        fun sample() {
            var loading = false
            val url = "https://ghfast.top/https://github.com/EhTagTranslation/Database/releases/download/v6.12139.1/db.full.json.gz"
            val file = File(System.getProperty("java.io.tmpdir"), url.toHttpUrl().encodedPathSegments.last())
            if (file.exists()) file.delete()
            file.parentFile?.mkdirs()

            url.downloadFile(
                FileDownloadCallback(
                    fos = file.outputStream(),
                    onProgress = { p ->
                        println("[进度] ${file.name} ${p.text}")
                    },
                    onSuccess = { p ->
                        loading = true
                        println("[下载完毕] ${file.name} ${p.text}")
                    },
                    onFailed = { t ->
                        loading = true
                        println("[下载失败] ${file.name}")
                        file.delete()
                        t.printStackTrace()
                    }
                )
            )

            while (!loading) {
                Thread.sleep(1000)
            }
        }

        fun sampleSync() {
            val url = "https://ghfast.top/https://github.com/EhTagTranslation/Database/releases/download/v6.12139.1/db.full.json.gz"
            val file = File(System.getProperty("java.io.tmpdir"), url.toHttpUrl().encodedPathSegments.last())
            if (file.exists()) file.delete()
            file.parentFile?.mkdirs()

            val response = build().downloadFile(url).execute()
            val body = response.body()
            val progress = body?.byteStream()?.copyToWithProgress(body.contentLength(), file.outputStream()) { println("[进度] ${file.name} ${it.text}") }

            println("[下载完毕] ${file.name} ${progress?.text}")
        }
    }
}