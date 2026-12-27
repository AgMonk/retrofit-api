package gf2

import kot.gin.retrofit.common.retrofit.interceptor.DebugLogInterceptor
import kot.gin.retrofit.repository.GF2BbsApiRepository
import java.io.File

/**
 * @author hjg71
 * @since 2026/4/10 11:19
 */
open class TestBase {
    val repo = GF2BbsApiRepository(
        token = File("runtime", "gf2bbstoken.txt").readText(),
        logInterceptor = DebugLogInterceptor()
    )
}