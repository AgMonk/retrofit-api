package fanbox

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.fanbox.parameter.CreatorUserIdParam
import org.junit.jupiter.api.Test
import repo

/**
 * @author BX-Gin
 * @since 2025/2/17 15:21
 */
class FollowApiTest {
    private val repo = repo()
    private val api = repo.followApi
    private val creatorUserId = 68447570

    @Test
    fun deleteTest() {
        api.delete(CreatorUserIdParam(creatorUserId)).printBody()
    }

    @Test
    fun createTest() {
        api.create(CreatorUserIdParam(creatorUserId)).printBody()
    }

}