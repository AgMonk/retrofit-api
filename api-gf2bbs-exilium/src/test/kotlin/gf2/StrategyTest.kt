package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/4/11 22:20
 */
class StrategyTest : TestBase() {
    val api = repo.strategyApi

    @Test
    fun strategyCollection() {
        api.strategyCollection(826).printBody()
    }

    @Test
    fun strategy() {
        api.strategy().printBody()
    }
}