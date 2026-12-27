import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository.Companion.defaultClient
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.proxy
import kot.gin.retrofit.iwara.repository.IwaraApiRepository
import java.io.File

/**
 * @author BX-Gin
 * @since 2025/2/18 11:32
 */
open class BaseTest {
    protected val repository = repo()

    companion object {
        private fun repo() = IwaraApiRepository(
            refreshToken = File("iwarajwt.txt").readText(),
            client = defaultClient().newBuilder().proxy(proxy()).build(),
            logInterceptor = DebugLogInterceptor()
        )
    }
}