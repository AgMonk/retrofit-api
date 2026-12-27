package kot.gin.retrofit.utils

import java.util.*
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * 加密工具类，对应前端 gf2-bbs-vue/src/utils/CryptoUtils.ts
 * @author Gin
 * @since 2026/6/17
 */
object CryptoUtils {
    /** AES-CBC 加密使用的密钥 / IV（与前端 CryptoUtils.encryptAccount 保持一致） */
    private const val SECRET = "a86a86^oH\$04r6A1"

    private val secretBytes: ByteArray = SECRET.toByteArray(Charsets.UTF_8)
    private val secretKey = SecretKeySpec(secretBytes, "AES")
    private val iv = IvParameterSpec(secretBytes)

    /**
     * 对账号（手机号 / 邮箱）进行 AES-CBC 加密，返回 URL 安全的 Base64 字符串。
     *
     * 对应前端：
     * ```
     * CryptoJS.AES.encrypt(text, key, { iv, mode: CBC, padding: Pkcs7 })
     *   .ciphertext.toString(Base64)
     *   .replace('+','-').replace('/','_').replace(/=+$/,'')
     * ```
     *
     * 说明：AES 分组长度为 16 字节，JDK 的 `PKCS5Padding` 与 CryptoJS 的 `PKCS7Padding`
     * 在此场景下产生的填充字节完全一致。
     *
     * @param text 待加密的明文
     * @return URL 安全 Base64（`+`→`-`，`/`→`_`，去除末尾 `=`）
     */
    fun encryptAccount(text: String): String {
        val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, iv)
        val encrypted = cipher.doFinal(text.toByteArray(Charsets.UTF_8))
        return Base64.getUrlEncoder().withoutPadding().encodeToString(encrypted)
    }
}
