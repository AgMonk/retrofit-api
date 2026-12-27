package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.search.SearchParam
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/4/10 11:21
 */
class SearchTest : TestBase() {
    val api = repo.searchApi

    @Test
    fun hotWord() {
        api.hotWord().printBody()
    }

    @Test
    fun searchTopic() {
        api.searchTopic(SearchParam.Topic("ro", categoryId = 2)).printBody()
    }

    @Test
    fun searchUser() {
        api.searchUser(SearchParam.User("ro")).printBody()
    }

    @Test
    fun searchTheme() {
        api.searchTheme(SearchParam.Theme("可露凯")).printBody()
    }
}