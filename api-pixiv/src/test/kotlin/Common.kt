import com.fasterxml.jackson.databind.DeserializationFeature
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.pixiv.repository.PixivApiRepository
import java.io.File

/**
 * @author BX-Gin
 * @since 2025/2/5 16:50
 */
class Common {
    companion object {
        fun factory() = PixivApiRepository(
            phpSessId = File("runtime", "pixiv-cookie.txt").readText(),
            logInterceptor = DebugLogInterceptor(),
            objectMapper = JacksonUtils.defaultMapper()
                .enable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES),

        )
    }
}