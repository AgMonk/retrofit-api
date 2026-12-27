import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.gitee.repository.GiteeApiRepository
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/5/7 01:24
 */
class ReleaseTest {
    val api = GiteeApiRepository().releaseApi

    @Test
    fun list() {
        api.list("AgMonk", "GF2GameCommunity").printBody()
    }

}