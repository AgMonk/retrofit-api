package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/4/10 11:21
 */
class IndexTest : TestBase() {
    val api = repo.indexApi

    @Test
    fun banner() {
        api.banner().printBody()
    }

    @Test
    fun categoryList() {
        api.categoryList().printBody()
    }

    @Test
    fun recruitList() {
        api.recruitList().printBody()
    }
}