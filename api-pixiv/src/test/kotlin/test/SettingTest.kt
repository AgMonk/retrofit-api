package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.HideAiWorksParam
import kot.gin.retrofit.pixiv.parameter.UserXRestrictParam
import kot.gin.retrofit.pixiv.response.enums.XRestrict
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 15:05
 */
class SettingTest {
    private val factory = Common.factory()
    private val api = factory.settingApi
    private val userId = 16679661
    private val myUserId = 57680761

    @Test
    fun accountTest() {
        api.account().printBody()
    }

    @Test
    fun settingTest() {
        api.setting().printBody()
    }

    @Test
    fun selfTest() {
        api.self().printBody()
    }


    @Test
    fun hideAiWorksTest() {
        api.hideAiWorks(HideAiWorksParam(1)).printBody()
    }

    @Test
    fun xRestrictTest() {
        api.xRestrict(UserXRestrictParam(XRestrict.SAFE)).printBody()
    }

    @Test
    fun notificationUpdateTest() {
        api.notificationUpdate("rating_flg", 0).printBody()
    }
}

