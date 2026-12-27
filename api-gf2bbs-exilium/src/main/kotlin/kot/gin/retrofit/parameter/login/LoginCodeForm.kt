package kot.gin.retrofit.parameter.login

import kot.gin.retrofit.utils.CryptoUtils

/**
 * 验证码登录表单。[phoneNumber] 会在构造时经 [CryptoUtils.encryptAccount] 加密后作为 [accountName] 提交。
 *
 * @author hjg71
 * @since 2026/4/9 15:19
 */
@Suppress("MemberVisibilityCanBePrivate")
class LoginCodeForm(phoneNumber: String, val code: String, val graphCode: String = "") {
    val accountName: String = CryptoUtils.encryptAccount(phoneNumber)
}
