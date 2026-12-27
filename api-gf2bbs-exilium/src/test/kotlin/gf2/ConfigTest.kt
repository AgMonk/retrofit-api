package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.config.PrivacyForm
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/4/10 11:21
 */
class ConfigTest : TestBase() {
    val api = repo.configApi

    @Test
    fun privacy() {
        api.privacy().printBody()
    }

    @Test
    fun setPrivacy() {
        api.setPrivacy(PrivacyForm(1)).printBody()
    }

    @Test
    fun modify() {
//        api.modify(UserModifyForm(
//        )).printBody()
    }

    @Test
    fun avatarList() {
        api.avatarList().printBody()
    }

    @Test
    fun avatarFrameList() {
        api.avatarFrameList().printBody()
    }
}