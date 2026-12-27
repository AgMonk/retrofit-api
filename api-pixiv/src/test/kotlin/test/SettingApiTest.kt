package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/6 14:32
 */
class SettingApiTest {
    private val factory = Common.factory()
    private val api = factory.settingApi

    @Test
    fun accountTest() {
        api.account().printBody()
    }
}