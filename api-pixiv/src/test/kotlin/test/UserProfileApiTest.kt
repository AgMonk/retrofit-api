package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.toMultipartBody
import java.io.File
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/11 15:04
 */
class UserProfileApiTest {
    private val factory = Common.factory()
    private val api = factory.userProfileApi
    private val myUserId = 57680761
    private val cover = File("temp", "cover.png")
    private val avatar = File("temp", "avatar.png")

    @Test
    fun myProfileTest() {
        api.myProfile().printBody()
    }

    @Test
    fun coverDeleteTest() {
        api.coverDelete(myUserId).printBody()
    }

    @Test
    fun coverUploadTest() {
        api.coverUpload(myUserId, cover.toMultipartBody("upfile")).printBody()
    }

    @Test
    fun updateTest() {
        val myProfile = api.myProfile().execute().body()?.body ?: return
        api.update(myProfile.buildForm(avatar = avatar, cover = cover)).printBody()
    }
}