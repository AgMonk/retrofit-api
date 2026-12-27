package kot.gin.retrofit

import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.parameter.login.LoginPwdForm
import kot.gin.retrofit.repository.GF2BbsApiRepository
import java.io.File

fun main() {
    val repo = GF2BbsApiRepository(
        logInterceptor = DebugLogInterceptor()
    )
    val loginApi = repo.loginApi
    print("输入用户名:")
    val username = readln()
    print("输入密码:")
    val password = readln()
    print("输入用户名类型(phone | mail):")
    val source = readln()
    val loginResult = loginApi.loginPwd(LoginPwdForm(username, password, source)).execute().body()?.data?.account ?: return

    loginResult.printJson()

    val tokenFile = File("runtime", "gf2bbstoken.txt")
    tokenFile.parentFile?.mkdirs()
    tokenFile.writeText(loginResult.token)
}

