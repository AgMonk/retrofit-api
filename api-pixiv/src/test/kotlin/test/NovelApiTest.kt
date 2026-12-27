package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.NovelIdParam
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 10:21
 */
class NovelApiTest {
    private val factory = Common.factory()
    private val api = factory.novelApi
    private val id = 15809265

    @Test
    fun detailTest() {
        api.detail(18703306).printBody()
    }

    @Test
    fun recommendTest() {
        api.recommend(id, 20).printBody()
    }

    @Test
    fun recommendsTest() {
        api.recommends(setOf(23687504, 23083637, 21501670, 19717233)).printBody()
    }

    @Test
    fun likeTest() {
        api.like(NovelIdParam(id)).printBody()
    }
}