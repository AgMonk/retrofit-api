package kot.gin.retrofit.exhentai.api

import kot.gin.retrofit.common.retrofit.annotation.SField
import kot.gin.retrofit.common.retrofit.annotation.SFields
import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryDetail
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryFavorite
import kot.gin.retrofit.exhentai.response.image.ExImagePreview
import kot.gin.retrofit.exhentai.response.image.ExImagePreviewUri
import kot.gin.retrofit.exhentai.response.torrent.ExGalleryTorrentData
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.*

/**
 * @author BX-Gin
 * @since 2025/2/13 17:13
 */
interface ExGalleryApi {
    /**
     * 获取画廊详情
     * @param gid 画廊ID
     * @param token 画廊Token
     * @param hc 显示完整评论区时传1
     * @param pageIndex 页码序号，从0开始
     */
    @GET("g/{gid}/{token}")
    fun detail(
        @Path("gid") gid: Int,
        @Path("token") token: String,
        @Query("hc") hc: Int? = null,
        @Query("p") pageIndex: Int? = null,
    ): Call<ExGalleryDetail>

    /**
     * 查询画廊的种子信息
     * @param gid 画廊ID
     * @param token 画廊Token
     */
    @GET("gallerytorrents.php")
    fun torrents(@Query("gid") gid: Int, @Query("t") token: String): Call<ExGalleryTorrentData>

    /**
     * 图片预览
     * @param token 来自 [ExImagePreviewUri.token]
     * @param id 来自 [ExImagePreviewUri.id]
     * @return Call<ExImagePreview>
     */
    @GET("s/{token}/{id}")
    fun preview(@Path("token") token: String, @Path("id") id: String): Call<ExImagePreview>

    /**
     * 查询画廊的收藏状态
     * @param gid Int
     * @param token String
     * @return Call<ExGalleryFavorite>
     */
    @GET(FAVORITE_PATH)
    @SQuery("act", "addfav")
    fun favorite(@Query("gid") gid: Int, @Query("t") token: String): Call<ExGalleryFavorite>

    /**
     * 将画廊放入指定收藏夹
     * @param gid Int
     * @param token String
     * @param index 收藏夹序号
     * @param note 备注
     * @return Call<ResponseBody>
     */
    @FormUrlEncoded
    @POST(FAVORITE_PATH)
    @SQuery("act", "addfav")
    @SField("update", "1")
    fun favorUpdate(
        @Query("gid") gid: Int,
        @Query("t") token: String,
        @Field("favcat") index: Int,
        @Field("favnote") note: String = "",
    ): Call<ResponseBody>

    /**
     * 从收藏夹中删除画廊
     * @param gid Int
     * @param token String
     * @param note 无效参数
     * @return Call<ExGalleryFavorite>
     */
    @FormUrlEncoded
    @POST(FAVORITE_PATH)
    @SQuery("act", "addfav")
    @SFields(
        [
            SField("update", "1"),
            SField("favcat", "favdel"),
        ]
    )
    fun favorDelete(@Query("gid") gid: Int, @Query("t") token: String, @Field("favnote") note: String = ""): Call<ExGalleryFavorite>

    companion object {
        private const val FAVORITE_PATH = "gallerypopups.php"
    }
}