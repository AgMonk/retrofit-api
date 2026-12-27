package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.base.PageParam
import kot.gin.retrofit.parameter.theme.ThemeDetailForm
import kot.gin.retrofit.parameter.theme.ThemeSearchForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.theme.ThemeDetail
import kot.gin.retrofit.response.theme.ThemeInfo
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * 话题接口
 * @author Gin
 * @since 2026/4/11 22:35
 */
interface ThemeApi {
    @POST("/community/hot_theme")
    fun hotTheme(): GF2Call<ThemeInfo.P>

    @POST("/community/theme_list")
    fun themeList(@Body param: PageParam = PageParam()): GF2Call<ThemeDetail.P>

    @POST("/community/theme_detail")
    fun themeDetail(@Body param: ThemeDetailForm): GF2Call<ThemeDetail.S>

    @POST("/community/search_theme")
    fun themeSearch(@Body param: ThemeSearchForm): GF2Call<ThemeInfo.P>
}