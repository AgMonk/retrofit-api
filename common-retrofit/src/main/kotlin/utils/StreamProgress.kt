package kot.gin.retrofit.common.retrofit.utils

import java.io.InputStream
import java.io.OutputStream

/**
 * 流传输进度监控
 * @author BX-Gin
 * @since 2025/2/15 16:04
 * @param total 总进度
 * @param current 当前进度
 * @param timeCost 已耗时 - ms
 * @param start 下载开始的时间戳
 * @param percent 下载进度百分比，精确到2位小数

 */
@Suppress("MemberVisibilityCanBePrivate")
data class StreamProgress(
    val total: Long,
    val timeCost: Long = 0,
    val current: Long = 0,
    val start: Long = System.currentTimeMillis(),
    val percent: Double = 0.0,
) {
    val text: String
        get() = "当前进度：${current}/${total} 进度百分比：${percent}% 已耗时：${timeCost}ms"

    /**
     * 更新进度
     * @param progress 当前进度
     * @return DownloadProgress
     */
    fun update(progress: Long) = copy(
        current = progress,
        timeCost = System.currentTimeMillis() - start,
        percent = (progress * 10000.0 / total).toInt() / 100.0
    )

    companion object {
        /**
         * 将输入流复制到输出流，并提供进度更新和成功完成的回调
         * 此函数通过[OutputStream]扩展了[InputStream]，允许在复制过程中跟踪进度
         *
         * @param total 需要复制的总字节数，用于计算进度
         * @param outputStream 要将数据复制到的输出流
         * @param bufferSize 用于复制的缓冲区大小，默认为[DEFAULT_BUFFER_SIZE]
         * @param onProgress 进度更新时调用的回调函数，接收当前的[StreamProgress]对象
         */
        fun InputStream.copyToWithProgress(
            total: Long,
            outputStream: OutputStream,
            bufferSize: Int = DEFAULT_BUFFER_SIZE,
            onProgress: (StreamProgress) -> Unit = {},
        ): StreamProgress {
            // 当前进度
            var current = 0L
            // 流传输进度
            val progress = StreamProgress(total)

            // 使用use函数确保输入流和输出流在操作完成后正确关闭
            this.use { ins ->
                outputStream.use { os ->
                    // 创建缓冲区
                    val buffer = ByteArray(bufferSize)
                    var read: Int
                    // 循环读取输入流的数据并写入输出流
                    while (ins.read(buffer).also { read = it } != -1) {
                        os.write(buffer, 0, read)
                        // 更新当前字节数
                        current += read
                        // 调用进度更新回调
                        onProgress(progress.update(current))
                    }
                }
            }
            // 返回完成的进度
            return progress.update(current)
        }
    }
}