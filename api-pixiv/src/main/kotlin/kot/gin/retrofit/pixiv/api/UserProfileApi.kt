package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.setting.MyProfile
import kot.gin.retrofit.pixiv.response.user.UserInfoFull
import kot.gin.retrofit.pixiv.toMultipartBody
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import java.io.File

/**
 * 当前用户的个人资料，查询和修改
 * @author BX-Gin
 * @since 2025/2/11 15:02
 */
interface UserProfileApi {
    /**
     * 查询我的个人资料
     * @return PixivCall<MyProfile>
     */
    @GET("$AJAX_PREFIX/my_profile")
    fun myProfile(): PixivCall<MyProfile>

    /**
     * 修改个人资料信息
     * @param form 使用 [MyProfile.buildForm] 构造
     * @return PixivCall<UserInfoFull>
     */
    @POST("$AJAX_PREFIX/my_profile/update")
    fun update(@Body form: MultipartBody): PixivCall<UserInfoFull>

    /**
     * 删除封面图片
     * @param userId 用户ID
     * @return PixivCall<Void>
     */
    @POST("${COVER_PREFIX}/delete")
    fun coverDelete(@Path("userId") userId: Int): PixivCall<Void>

    /**
     * 上传封面图片
     * @param userId 用户ID
     * @param body 使用 File.toMultipartBody("upfile") 进行构建
     * @see [File.toMultipartBody]
     * @return PixivCall<HashMap<String,String>> 返回图片地址, key = profileCoverImage
     */
    @POST("$COVER_PREFIX/upload")
    fun coverUpload(@Path("userId") userId: Int, @Body body: MultipartBody): PixivCall<HashMap<String, String>>


    companion object {
        const val PREFIX = "$AJAX_PREFIX/settings"
        const val COVER_PREFIX = "$AJAX_PREFIX/user/{userId}/coverImage"
    }
}