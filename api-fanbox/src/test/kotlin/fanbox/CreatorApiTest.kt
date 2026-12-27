package fanbox

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import org.junit.jupiter.api.Test
import repo

/**
 * @author BX-Gin
 * @since 2025/2/17 14:18
 */
class CreatorApiTest {
    private val repo = repo()
    private val api = repo.creatorApi

    @Test
    fun getTest() {
        api.get("nawo019").printBody()
    }

    @Test
    fun listRecommendedTest() {
        api.listRecommended().printBody()
    }

    @Test
    fun listRelatedTest() {
        api.listRelated(68447570).printBody()
    }


}