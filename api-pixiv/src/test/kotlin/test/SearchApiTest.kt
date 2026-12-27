package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.IllustType
import kotlin.test.Test


/**
 * @author BX-Gin
 * @since 2025/2/6 09:58
 */
class SearchApiTest {
    private val factory = Common.factory()
    private val api = factory.searchApi
    private val keywords = "RO635"

    @Test
    fun suggestionTest() {
        api.suggestion().printBody()
    }

    @Test
    fun illustrationsTest() {
        api.illustrations("RO635", illustType = IllustType.MANGA).printBody()
//        api.illustrations("少女前线", illustType = IllustType.MANGA).printBody()
    }

    @Test
    fun novelsTest() {
        api.novels(keywords).printBody()
    }
}