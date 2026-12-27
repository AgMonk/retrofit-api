package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.response.enums.Restrict
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 14:45
 */
class UserFollowApiTest {
    private val factory = Common.factory()
    private val api = factory.userFollowApi
    private val userId = 16679661

    @Test
    fun unfollowTest() {
        api.unfollow(userId).printBody()
    }

    @Test
    fun followTest() {
        api.follow(userId).execute()
    }

    @Test
    fun followingTest() {
        api.following(57680761).printBody()
    }

    @Test
    fun detailsTest() {
        api.details(userId).printBody()
    }

    @Test
    fun restrictTest() {
        api.restrict(userId, Restrict.PRIVATE).printBody()
    }
}