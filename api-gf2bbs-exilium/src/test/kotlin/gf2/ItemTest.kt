package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.item.ExchangeItemForm
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/4/10 11:21
 */
class ItemTest : TestBase(){
    val api = repo.itemApi
    @Test
    fun list(){
        api.exchangeList().printBody()
    }

    @Test
    fun exchange(){
        api.exchange(ExchangeItemForm(1)).printBody()
    }
}