package iwara

import BaseTest
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.iwara.parameter.LoginForm
import java.io.File
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/17 16:15
 */
class UserApiTest : BaseTest() {
    private val api = repository.userApi
    private val userId = "c7e86583-cb95-48f6-b713-fac62df1c7a9"
    private val username = "user912726"

    init {
        println("[DEBUG] 初始化完毕")
    }

    @Test
    fun loginTest() {
        val loginForm = JacksonUtils.defaultMapper().readValue(File("iwara.json"), LoginForm::class.java)
        api.login(loginForm).printBody()
        api.accessToken().printBody()
    }

    @Test
    fun accessTokenTest() {
        api.accessToken().printBody()
    }

    @Test
    fun infoTest() {
        api.info().printBody()
    }

    @Test
    fun countTest() {
        api.counts().printBody()
    }

    @Test
    fun followingTest() {
        api.following(userId).printBody()
    }

    @Test
    fun followersTest() {
        api.followers(userId).printBody()
    }

    @Test
    fun profileTest() {
        api.profile(username).printBody()
    }
}