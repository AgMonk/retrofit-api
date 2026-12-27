import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository.Companion.defaultClient
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.proxy
import kot.gin.retrofit.github.repository.GithubApiRepository

/**
 * @author Gin
 * @since 2025/2/15 01:20
 */

fun githubRepo() = GithubApiRepository(
    client = defaultClient().newBuilder().proxy(proxy()).build(),
    logInterceptor = DebugLogInterceptor()
)

