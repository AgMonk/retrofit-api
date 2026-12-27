package kot.gin.retrofit.parameter.login

import kot.gin.retrofit.utils.CryptoUtils

/**
 *
 * @author hjg71
 * @since 2026/4/9 15:19
 */
@Suppress("MemberVisibilityCanBePrivate")

class FetchCodeForm(phoneNumber: String, val graphCode: String = "") {
    val accountName: String = CryptoUtils.encryptAccount(phoneNumber)
}