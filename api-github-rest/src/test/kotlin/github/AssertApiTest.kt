package github

import kot.gin.retrofit.github.api.AssetApi
import kotlin.test.Test

/**
 * @author Gin
 * @since 2025/2/15 01:21
 */
class AssertApiTest {
    // private val repository = GithubAssetRepository(PROXY_HOST)
    // private val api = repository.assetApi
    // private val owner = "EhTagTranslation"
    // private val repo = "Database"


    @Test
    fun download() {
        val file = AssetApi.sample {
            println("[进度] ${it.text}")
        }

        println("file = ${file}")
    }

}