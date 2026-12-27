package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.pixiv.parameter.RankingContent
import kot.gin.retrofit.pixiv.parameter.RankingMode
import kot.gin.retrofit.pixiv.response.ranking.RankingResultIllust
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * @author BX-Gin
 * @since 2025/2/8 14:46
 */
interface RankingApi {
    /**
     * 查询绘画排行榜
     * @param page 页码?
     * @param mode RankingMode?
     * @param content RankingContent?
     * @param date 日期，格式： yyyyMMdd
     * @return Call<RankingResultIllust>
     */
    @GET("ranking.php")
    @SQuery("format", "json")
    fun illustRanking(
        @Query("mode") mode: RankingMode,
        @Query("content") content: RankingContent,
        @Query("p") page: Int = 1,
        @Query("date") date: String? = null,
    ): Call<RankingResultIllust>
}