package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.result.CommissionResult
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * 用户约稿相关API
 * @author BX-Gin
 * @since 2025/2/8 11:05
 */
interface UserCommissionApi {

    @GET(PREFIX)
    fun received(@Path("userId") userId: Long): PixivCall<CommissionResult>

    @GET("$PREFIX/sent")
    fun sent(@Path("userId") userId: Long): PixivCall<CommissionResult>


    companion object {
        const val PREFIX = "$AJAX_PREFIX/commission/page/users/{userId}/request"
    }
}