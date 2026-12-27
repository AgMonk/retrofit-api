import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository.Companion.defaultClient
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.proxy
import kot.gin.retrofit.fanbox.repository.FanboxApiRepository
import java.io.File

/**
 * @author BX-Gin
 * @since 2025/2/17 14:19
 */


fun repo() = FanboxApiRepository(
    sessId = File("fanboxtoken.txt").readText(),
    token = File("fanboxcrsf.txt").readText(),
    client = defaultClient().newBuilder()
        .proxy(proxy()).build(),
    logInterceptor = DebugLogInterceptor()
)