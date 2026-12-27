package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/8 11:08
 */
class UserCommissionApiTest {
    private val factory = Common.factory()
    private val api = factory.userCommissionApi

    @Test
    fun receivedTest() {
        api.received(20670838).printBody()
    }

    @Test
    fun sentTest() {
        api.sent(67898338).printBody()
    }
}