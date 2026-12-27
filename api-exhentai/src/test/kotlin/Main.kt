import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository.Companion.defaultClient
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.proxy
import kot.gin.retrofit.exhentai.interceptor.ExCookie
import kot.gin.retrofit.exhentai.repository.ExHentaiApiRepository
import java.io.File

private fun cookie(): ExCookie = JacksonUtils.defaultMapper().readValue(File("excookie.json"), ExCookie::class.java)

fun exRepository() = ExHentaiApiRepository(
    exCookie = cookie(),
    client = defaultClient().newBuilder().proxy(proxy()).build(),
    logInterceptor = DebugLogInterceptor()
)

