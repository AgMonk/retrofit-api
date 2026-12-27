package kot.gin.retrofit.pixiv.utils

import com.madgag.gif.fmsware.AnimatedGifEncoder
import kot.gin.retrofit.pixiv.response.work.illust.UgoiraMeta
import kot.gin.retrofit.pixiv.response.work.illust.UgoiraMeta.Frame
import java.io.File
import java.util.zip.ZipFile
import javax.imageio.ImageIO

/**
 * 动图工具类
 * @author BX-Gin
 * @since 2025/3/8 13:58
 */
class UgoiraUtils {

    companion object {
        /**
         * 将ugoira压缩包转换为gif动图
         * @param file 压缩包文件, 文件名形如 ****_ugoira1920x1080.zip
         * @param frames 帧数据, 来自 [UgoiraMeta.frames]，frames和 delay 二选一
         * @param delay 固定帧间隔, 毫秒，frames和 delay 二选一
         * @param output 输出文件
         * @return 输出文件
         */
        fun ugoiraToGif(
            file: File,
            output: File? = null,
            frames: List<Frame>? = null,
            delay: Int? = null,
        ): File {
            if (frames.isNullOrEmpty() && delay == null) throw RuntimeException("frames 和 delay 需至少提供一个")

            val zipFile = ZipFile(file)
            val outputFile = output ?: File(file.parentFile, "${file.nameWithoutExtension}.gif")
            if (outputFile.exists()) outputFile.delete()
            val gifEncoder = AnimatedGifEncoder().also { it.setRepeat(0) }
            var index = 0
            outputFile.outputStream().use { os ->
                gifEncoder.start(os)
                zipFile.entries().iterator().forEach { entry ->
                    val delay = frames?.getOrNull(index)?.delay ?: delay!!
                    zipFile.getInputStream(entry).use { zis ->
                        val bufferedImage = ImageIO.read(zis)
                        // 第一张图片，设置宽高
                        if (index == 0) {
                            gifEncoder.setSize(bufferedImage.width, bufferedImage.height)
                        }
                        gifEncoder.setDelay(delay)
                        gifEncoder.addFrame(bufferedImage)
                    }
                    index++
                }
                gifEncoder.finish()
            }
            zipFile.close()
            return outputFile
        }

        /**
         * 将ugoira压缩包转换为gif动图
         * @param frames 帧数据, 来自 [UgoiraMeta.frames]，frames和 delay 二选一
         * @param delay 固定帧间隔, 毫秒，frames和 delay 二选一
         * @param output 输出文件
         * @return 输出文件
         * @receiver [File]
         */
        fun File.ugoiraGif(output: File? = null, frames: List<Frame>? = null, delay: Int? = null) =
            ugoiraToGif(this, output, frames, delay)
    }
}