package fanbox

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import org.junit.jupiter.api.Test
import repo

/**
 * @author BX-Gin
 * @since 2025/2/17 14:47
 */
class PostApi {
    private val repo = repo()
    private val api = repo.postApi
    private val creatorId = "nawo019"


    @Test
    fun listCreatorTest() {
        api.listCreator(creatorId).printBody()
    }

    @Test
    fun paginateCreator() {
        api.paginateCreator(creatorId).printBody()
    }


}