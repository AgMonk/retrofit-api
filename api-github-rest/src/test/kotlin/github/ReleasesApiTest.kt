package github

import githubRepo
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author Gin
 * @since 2025/2/15 01:21
 */
class ReleasesApiTest {
    private val repository = githubRepo()
    private val api = repository.releasesApi
    private val owner = "EhTagTranslation"
    private val repo = "Database"


    @Test
    fun listTest() {
        api.list(owner, repo).printBody()
    }

    @Test
    fun latestTest() {
        api.latest(owner, repo).printBody()
    }
}