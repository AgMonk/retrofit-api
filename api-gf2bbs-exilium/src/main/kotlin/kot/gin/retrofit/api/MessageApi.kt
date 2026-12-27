package kot.gin.retrofit.api

import kot.gin.retrofit.enums.MessageType
import kot.gin.retrofit.parameter.message.ReadForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.message.MessageInfo
import kot.gin.retrofit.response.message.UnreadNums
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * 提醒消息接口
 * @author Gin
 * @since 2026/4/11 02:47
 */
interface MessageApi {
    /**
     * 获取未读消息数量
     */
    @GET("/community/message/unread_num")
    fun unreadNum(): GF2Call<UnreadNums>

    /**
     * 获取提醒消息
     * @param type 消息类型
     * @param page 页码
     * @param size 每页数量
     * @param isPc 传1时会直接清空该类型的未读状态
     */
    @GET("/community/message/list")
    fun list(
        @Query("type") type: MessageType,
        @Query("page_num") page: Int = 1,
        @Query("page_size") size: Int = 20,
        @Query("is_pc") isPc: Int = 0,
    ): GF2Call<MessageInfo.Body>

    @POST("/community/message/read")
    fun read(@Body form: ReadForm): GF2Call<Void>

    @POST("/community/message/read_all")
    fun readAll(): GF2Call<Void>
}