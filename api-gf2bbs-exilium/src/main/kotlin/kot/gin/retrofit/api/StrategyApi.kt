package kot.gin.retrofit.api

import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.strategy.StrategyGroup
import kot.gin.retrofit.response.strategy.StrategyModuleDetail
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * 攻略API
 * @author Gin
 * @since 2026/4/11 22:16
 */
interface StrategyApi {
    /**
     * 查询攻略分组列表
     * @param id [kot.gin.retrofit.response.strategy.StrategyModuleDetail.id]
     */
    @GET("/community/strategy_collection")
    fun strategyCollection(@Query("id")id:Int): GF2Call<StrategyModuleDetail.P>

    /**
     * 查询攻略主题列表
     */
    @GET("/community/strategy")
    fun strategy(): GF2Call<StrategyGroup.P>
}