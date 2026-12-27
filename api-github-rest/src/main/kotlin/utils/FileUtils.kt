package kot.gin.retrofit.github.utils

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.zip.GZIPInputStream

/**
 * @author Gin
 * @since 2025/2/15 00:49
 */
class FileUtils {

    companion object {
        /**
         * 解压 gzip 文件
         * @param outputFile 解压后的文件, 默认为 gzip 文件的父目录下的同名文件
         */
        fun File.gunzip(outputFile: File = File(this.parent, this.name.removeSuffix(".gz"))): File {
            if (outputFile.exists()) outputFile.delete()
            GZIPInputStream(FileInputStream(this)).use { gzipInputStream ->
                FileOutputStream(outputFile).use { outputStream ->
                    gzipInputStream.copyTo(outputStream)
                }
            }
            return outputFile
        }
    }
}