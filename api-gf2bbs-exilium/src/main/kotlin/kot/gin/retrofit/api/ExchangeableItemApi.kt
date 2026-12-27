package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.item.ExchangeItemForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.base.PageData
import kot.gin.retrofit.response.exchangeableItem.ExchangeableItem
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * 可兑换道具相关接口，包括查询可兑换道具列表，兑换道具
 * @author hjg71
 * @since 2026/4/10 11:04
 */
interface ExchangeableItemApi {
    /**
     * 查询可兑换道具列表
     */
    @GET("/community/item/exchange_list")
    fun exchangeList(): GF2Call<PageData<ExchangeableItem>>

    /**
     * 兑换道具
     */
    @POST("/community/item/exchange")
    fun exchange(@Body form: ExchangeItemForm): GF2Call<Void>
}