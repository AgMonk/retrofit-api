import kot.gin.retrofit.aria2.repository.Aria2ApiRepository
import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor

/**
 * @author BX-Gin
 * @since 2025/2/19 14:12
 */
open class BaseTest {
    protected val repository = Aria2ApiRepository(
        secret = "**secret**",
        debug = true,
        logInterceptor = DebugLogInterceptor()
    )
}