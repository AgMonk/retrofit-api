package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 14:11
 */
class UserApiTest {
    private val factory = Common.factory()
    private val api = factory.userApi
    private val userId = 16679661

    @Test
    fun infoTest() {
        api.info(userId).printBody()
    }

    @Test
    fun infoTestFull() {
        api.info(userId, 1).printBody()
    }

    @Test
    fun recommendTest() {
        api.recommend(userId).printBody()
    }


}