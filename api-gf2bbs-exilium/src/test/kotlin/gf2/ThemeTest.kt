package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.base.PageParam
import kot.gin.retrofit.parameter.theme.ThemeDetailForm
import kot.gin.retrofit.parameter.theme.ThemeSearchForm
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/4/11 22:43
 */
class ThemeTest : TestBase() {
    val api = repo.themeApi

    @Test
    fun hotTheme(){
        api.hotTheme().printBody()
    }

    @Test
    fun themeList(){
        api.themeList(PageParam()).printBody()
    }

    @Test
    fun themeDetail(){
        api.themeDetail(ThemeDetailForm(120)).printBody()
    }

    @Test
    fun themeSearch(){
        api.themeSearch(ThemeSearchForm("洛")).printBody()
    }
}