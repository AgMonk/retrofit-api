package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.IllustIdParam
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/5 16:49
 */
class IllustApiTest {
    private val factory = Common.factory()
    private val api = factory.illustApi

    @Test
    fun detailCommissionTest() {
        api.detail(99147997).printBody()
    }

    @Test
    fun detailMangaTest() {
        api.detail(122997446).printBody()
    }

    @Test
    fun detailUgoiraTest() {
        api.detail(109918850).printBody()
    }


    @Test
    fun ugoiraMetaTest() {
        api.ugoiraMeta(127975740).printBody()
    }

    @Test
    fun pagesTest() {
        api.pages(146094641).printBody()
    }

    @Test
    fun recommendTest() {
        api.recommend(99147997).printBody()
    }

    @Test
    fun recommendsTest() {
        api.recommends(setOf(125040055, 126891484, 126166540, 126906601)).printBody()
    }

    @Test
    fun likeTest() {
        api.like(IllustIdParam(99147997)).printBody()
    }
}