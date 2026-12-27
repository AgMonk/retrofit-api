package kot.gin.retrofit.iwara.api

import kot.gin.retrofit.iwara.parameter.CommentForm
import kot.gin.retrofit.iwara.response.comment.IwaraComment
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * 评论相关接口
 * @author BX-Gin
 * @since 2025/2/19 10:21
 */
interface CommentApi {
    @PUT("$PREFIX_COMMENT/{id}")
    fun update(@Path("id") commentId: String, @Body form: CommentForm): Call<IwaraComment>

    @DELETE("$PREFIX_COMMENT/{id}")
    fun delete(@Path("id") commentId: String): Call<Void>

    companion object {
        const val PREFIX_COMMENT = "comment"
    }
}