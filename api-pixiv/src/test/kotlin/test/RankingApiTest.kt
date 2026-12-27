package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.RankingContent
import kot.gin.retrofit.pixiv.parameter.RankingMode
import org.junit.jupiter.api.Test

/**
 * @author BX-Gin
 * @since 2025/2/8 14:51
 */
class RankingApiTest {
    private val factory = Common.factory()
    private val api = factory.rankingApi

    @Test
    fun dailyTest() {
        api.illustRanking(RankingMode.DAILY, RankingContent.MANGA, 1).printBody()
    }
}