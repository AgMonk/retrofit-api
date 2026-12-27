package kot.gin.retrofit.api

import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.index.BannerInfo
import kot.gin.retrofit.response.index.RecruitInfo
import kot.gin.retrofit.response.index.TopicCategory
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * 首页信息接口
 * @author hjg71
 * @since 2026/4/10 14:12
 */
interface IndexApi {
    /**
     * 获取banner信息
     */
    @GET("/community/banner")
    fun banner(): GF2Call<BannerInfo.P>

    /**
     * 获取分类列表
     */
    @GET("/community/category_list")
    fun categoryList(): GF2Call<TopicCategory.P>

    /**
     * 获取首页招募活动入口列表
     */
    @POST("/community/topic_recruit_list")
    fun recruitList(): GF2Call<List<RecruitInfo>>
}