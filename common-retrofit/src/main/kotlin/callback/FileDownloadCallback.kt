package kot.gin.retrofit.common.retrofit.callback

import kot.gin.retrofit.common.retrofit.utils.StreamProgress
import kot.gin.retrofit.common.retrofit.utils.StreamProgress.Companion.copyToWithProgress
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.FileOutputStream

/**
 * 下载文件回调, 可实时更新下载进度
 * @author BX-Gin
 * @since 2025/2/15 10:07
 * @property file 下载目标文件
 */
open class FileDownloadCallback(
    private val fos: FileOutputStream,
    private val bufferSize: Int = DEFAULT_BUFFER_SIZE,
    private val onProgress: (StreamProgress) -> Unit = {},
    private val onSuccess: (StreamProgress) -> Unit = {},
    private val onFailed: (e: Throwable) -> Unit = { it.printStackTrace() },
) : Callback<ResponseBody> {
    final override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
        // 检查响应是否成功
        if (response.isSuccessful) {
            // 获取响应体
            response.body()?.apply {
                try {
                    byteStream().copyToWithProgress(
                        total = contentLength(),
                        outputStream = fos,
                        bufferSize = bufferSize,
                        onProgress = onProgress
                    ).apply { onSuccess(this) }
                } catch (e: Exception) {
                    onFailed(e)
                }
            }
        } else {
            // 响应不成功时调用失败回调
            onFailed(Throwable("${response.code()}: ${response.message()}"))
        }
    }

    override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
        onFailed(t)
    }
}
