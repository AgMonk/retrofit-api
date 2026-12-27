package fanbox

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import org.junit.jupiter.api.Test
import repo

/**
 * @author BX-Gin
 * @since 2025/2/17 15:00
 */
class MetadataApiTest {
    private val repo = repo()
    private val api = repo.metadataApi

    @Test
    fun test() {
        api.get().printBody()
    }

}