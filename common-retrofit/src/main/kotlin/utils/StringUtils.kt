package kot.gin.retrofit.common.retrofit.utils

import java.security.MessageDigest

/**
 * @author Gin
 * @since 2025/2/15 20:17
 */
class StringUtils {
    companion object{
        fun String.md5(): String {
            val bytes = this.toByteArray(Charsets.UTF_8)
            val md = MessageDigest.getInstance("MD5")
            val digest = md.digest(bytes)
            return digest.fold("") { str, it -> str + "%02x".format(it) }
        }
    }
}