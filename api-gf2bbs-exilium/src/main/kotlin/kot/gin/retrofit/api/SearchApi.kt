package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.search.SearchParam
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.base.PageData
import kot.gin.retrofit.response.search.HotWord
import kot.gin.retrofit.response.search.TopicSearch
import kot.gin.retrofit.response.search.UserInfoSearch
import kot.gin.retrofit.response.theme.ThemeSearch
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * 搜索接口
 * @author Gin
 * @since 2026/4/11 17:03
 */
interface SearchApi {
    /**
     * 获取搜索热词
     */
    @GET("/community/search/hot_word")
    fun hotWord(): GF2Call<HotWord.P>

    /**
     * 搜索主题
     * @param form 搜索主题参数
     */
    @POST("/community/search/info")
    fun searchTopic(@Body form: SearchParam.Topic): GF2Call<PageData<TopicSearch>>

    /**
     * 搜索用户
     * @param form 搜索用户参数
     */
    @POST("/community/search/info")
    fun searchUser(@Body form: SearchParam.User): GF2Call<PageData<UserInfoSearch>>

    /**
     * 搜索话题
     * @param form 搜索话题参数
     */
    @POST("/community/search/info")
    fun searchTheme(@Body form: SearchParam.Theme): GF2Call<PageData<ThemeSearch>>


}