package kot.gin.retrofit.aria2.api

import kot.gin.retrofit.aria2.Aria2Call
import kot.gin.retrofit.aria2.Aria2MultiCall
import kot.gin.retrofit.aria2.parameter.TaskOption
import kot.gin.retrofit.aria2.parameter.request.Aria2AllTasksRequest
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiAddUriRequest
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiCallRequest
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiStatusRequest
import kot.gin.retrofit.aria2.parameter.request.parameter.request.Aria2MultiRemoveResultRequest
import kot.gin.retrofit.aria2.parameter.request.parameter.request.parameter.request.parameter.request.Aria2MultiGetOptionRequest
import kot.gin.retrofit.aria2.repository.Aria2ApiRepository.Companion.DEFAULT_PATH
import kot.gin.retrofit.aria2.response.DownloadTask
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * @author BX-Gin
 * @since 2025/2/22 16:20
 */
interface MultiCallApi {
    /**
     * 通用多请求方法
     * @param path String
     * @param request 请求体对象
     * @return Aria2Call<Any>
     */
    @POST(Aria2Api.PATH)
    fun multiCall(@Body request: Aria2MultiCallRequest, @Path(Aria2Api.P) path: String = DEFAULT_PATH): Aria2Call<Any>

    /**
     * 查询所有任务
     */
    @POST(Aria2Api.PATH)
    fun allTasks(
        @Body request: Aria2AllTasksRequest = Aria2AllTasksRequest(),
        @Path(Aria2Api.P) path: String = DEFAULT_PATH,
    ): Aria2MultiCall<List<DownloadTask>>

    /**
     * 查询多个指定下载任务的信息
     * - 需保证gid的准确性，无法正确解析报错信息，如需处理报错信息则使用 [multiCall]
     */
    @POST(Aria2Api.PATH)
    fun multiStatus(
        @Body request: Aria2MultiStatusRequest,
        @Path(Aria2Api.P) path: String = DEFAULT_PATH,
    ): Aria2MultiCall<DownloadTask>

    /**
     * 批量添加下载任务
     */
    @POST(Aria2Api.PATH)
    fun multiAddUri(
        @Body request: Aria2MultiAddUriRequest,
        @Path(Aria2Api.P) path: String = DEFAULT_PATH,
    ): Aria2MultiCall<String>

    /**
     * 批量移除任务
     */
    @POST(Aria2Api.PATH)
    fun multiRemoveResult(
        @Body request: Aria2MultiRemoveResultRequest,
        @Path(Aria2Api.P) path: String = DEFAULT_PATH,
    ): Aria2MultiCall<String>

    /**
     * 批量获取下载选项
     */
    @POST(Aria2Api.PATH)
    fun multiGetOption(
        @Body request: Aria2MultiGetOptionRequest,
        @Path(Aria2Api.P) path: String = DEFAULT_PATH,
    ): Aria2MultiCall<TaskOption>

}