package gf2

import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.login.FetchCodeForm
import kot.gin.retrofit.parameter.login.LoginCodeForm
import kot.gin.retrofit.repository.GF2BbsApiRepository
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/4/9 15:27
 */
class LoginTest {
    val repo = GF2BbsApiRepository(
        logInterceptor = DebugLogInterceptor()
    )
    val api = repo.loginApi
    val phoneNumber = ""
    val password = ""

    @Test
    fun testFetchCode() {
        api.fetchCode(FetchCodeForm(phoneNumber)).printBody()
    }
    
    @Test
    fun testLoginCode() {
        api.loginCode(LoginCodeForm(phoneNumber, "243712")).printBody()
    }

    @Test
    fun testLoginPwd() {
    }
}