package kot.gin.retrofit.exhentai.api

import kot.gin.retrofit.exhentai.enums.GalleryMode
import kot.gin.retrofit.exhentai.enums.GalleryOrder
import kot.gin.retrofit.exhentai.parameter.AdvSearchParam
import kot.gin.retrofit.exhentai.parameter.GalleryTypes
import kot.gin.retrofit.exhentai.response.favorite.FavFolder
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryFavPage
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryPage
import retrofit2.Call
import retrofit2.http.*

/**
 * Exhentai 分页查询API
 * @author BX-Gin
 * @since 2025/2/12 15:27
 */
interface ExPagerApi {
    /**
     * 首页查询
     * @param banType 屏蔽的画廊类型
     * @param keywords 关键字
     * @param mode 画廊显示模式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param banType 屏蔽的画廊类型
     * @param prev 翻页参数：前
     * @param next 翻页参数：后
     * @param adv 额外查询参数
     * @return Call<ExGalleryPage>
     */
    @GET("/")
    fun main(
        @Query("f_search") keywords: String? = null,
        @Query("inline_set") mode: GalleryMode? = null,
        @Query("f_cats") banType: GalleryTypes? = null,
        @Query("prev") prev: Int? = null,
        @Query("next") next: Int? = null,
        @Query("advsearch") adv: AdvSearchParam? = null,
    ): Call<ExGalleryPage>

    /**
     * 订阅查询
     * @param banType 屏蔽的画廊类型
     * @param keywords 关键字
     * @param mode 画廊显示模式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param banType 屏蔽的画廊类型
     * @param prev 翻页参数：前
     * @param next 翻页参数：后
     * @param adv 额外查询参数
     * @return Call<ExGalleryPage>
     */
    @GET("watched")
    fun watched(
        @Query("f_search") keywords: String? = null,
        @Query("inline_set") mode: GalleryMode? = null,
        @Query("f_cats") banType: GalleryTypes? = null,
        @Query("prev") prev: Int? = null,
        @Query("next") next: Int? = null,
        @Query("advsearch") adv: AdvSearchParam? = null,
    ): Call<ExGalleryPage>

    /**
     * 热门查询
     * @param mode 画廊显示模式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param prev 翻页参数：前
     * @param next 翻页参数：后
     * @return Call<ExGalleryPage>
     */
    @GET("popular")
    fun popular(
        @Query("inline_set") mode: GalleryMode? = null,
        @Query("prev") prev: Int? = null,
        @Query("next") next: Int? = null,
    ): Call<ExGalleryPage>

    /**
     * 收藏查询
     * @param favFolderIndex [FavFolder.index] 收藏夹序号, 0~9
     * @param keywords 关键字
     * @param order 画廊排序方式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param mode 画廊显示模式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param prev 翻页参数：前
     * @param next 翻页参数：后
     * @return Call<ExGalleryPage>
     */
    @GET(FAVORITE_PATH)
    fun favorites(
        @Query("f_search") keywords: String? = null,
        @Query("favcat") favFolderIndex: Int? = null,
        @Query("inline_set") mode: GalleryMode? = null,
        @Query("inline_set") order: GalleryOrder? = null,
        @Query("prev") prev: Int? = null,
        @Query("next") next: Int? = null,
    ): Call<ExGalleryFavPage>

    /**
     * 收藏画廊批量操作，与 [favorites] 方法相同的参数部分表示执行操作之后执行的查询
     * @param favFolderIndex [FavFolder.index] 收藏夹序号, 0~9
     * @param keywords 关键字
     * @param order 画廊排序方式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param mode 画廊显示模式，如果填写将触发重定向，且将作为下一次查询的默认选项
     * @param prev 翻页参数：前
     * @param next 翻页参数：后
     * @param action 操作类型，移除收藏时填"delete",移动到其他收藏夹时填 "fav"+[FavFolder.index]
     * @param gidList 需要操作的画廊ID列表
     * @return Call<ExGalleryPage>
     */
    @FormUrlEncoded
    @POST(FAVORITE_PATH)
    fun favoritesUpdate(
        @Query("f_search") keywords: String? = null,
        @Query("favcat") favFolderIndex: Int? = null,
        @Query("inline_set") mode: GalleryMode? = null,
        @Query("inline_set") order: GalleryOrder? = null,
        @Query("prev") prev: Int? = null,
        @Query("next") next: Int? = null,
        @Field("ddact") action: String,
        @Field("modifygids[]") gidList: List<Int>,
    ): Call<ExGalleryFavPage>

    companion object {
        const val FAVORITE_PATH = "favorites.php"
    }
}