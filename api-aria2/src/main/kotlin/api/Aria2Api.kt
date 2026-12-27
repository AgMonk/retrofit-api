package kot.gin.retrofit.aria2.api

import kot.gin.retrofit.aria2.Aria2Call
import kot.gin.retrofit.aria2.enums.Aria2Method
import kot.gin.retrofit.aria2.enums.Aria2Method.*
import kot.gin.retrofit.aria2.parameter.TaskOption
import kot.gin.retrofit.aria2.parameter.request.Aria2Request
import kot.gin.retrofit.aria2.repository.Aria2ApiRepository.Companion.DEFAULT_PATH
import kot.gin.retrofit.aria2.response.DownloadTask
import kot.gin.retrofit.aria2.response.GlobalStat
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * @author BX-Gin
 * @since 2025/2/19 15:05
 */
interface Aria2Api {
    /**
     * 通用请求方法
     * @param T 响应类型
     * @param request 请求体对象，建议使用 [Aria2Method.toRequest] 方法构造
     * @return Aria2Response<T>
     */
    @POST(PATH)
    fun post(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<Any>

    /**
     * 查询任务列表
     * - 适配的方法类型： [TellStopped], [TellActive], [TellWaiting]
     * @param path String
     * @param request 请求体对象，建议使用 [Aria2Method.toRequest] 方法构造
     * @return Aria2Call<List<DownloadTask>>
     */
    @POST(PATH)
    fun taskList(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<List<DownloadTask>>

    /**
     * 修改操作，返回GID 或 其他字符串
     * - 适配的方法类型： [AddUri] , [Remove] , [Pause] , [Unpause] , [RemoveDownloadResult] , [PauseAll], [UnpauseAll],[ChangeOption], [PurgeDownloadResult],
     * @param path String
     * @param request 请求体对象，建议使用 [Aria2Method.toRequest] 方法构造
     * @return Aria2Call<String>
     */
    @POST(PATH)
    fun string(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<String>

    /**
     * 查询任务选项, 适配方法: [GetOption]
     */
    @POST(PATH)
    fun getOption(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<TaskOption>

    /**
     * 查询单个任务信息，适配方法: [TellStatus]
     * @param path String
     * @param request 请求体对象，建议使用 [Aria2Method.toRequest] 方法构造
     * @return Aria2Call<DownloadTask>
     */
    @POST(PATH)
    fun tellStatus(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<DownloadTask>

    /**
     * 修改等待队列中任务位置，适配方法: [ChangePosition]
     * @param path String
     * @param request 请求体对象，建议使用 [Aria2Method.toRequest] 方法构造
     * @return Aria2Call<DownloadTask>
     */
    @POST(PATH)
    fun changePosition(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<Int>

    /**
     * 获取全局统计信息，适配方法: [GetGlobalStat]
     * @param path String
     * @param request 请求体对象，建议使用 [Aria2Method.toRequest] 方法构造
     * @return Aria2Call<Int>
     */
    @POST(PATH)
    fun getGlobalStat(@Body request: Aria2Request, @Path(P) path: String = DEFAULT_PATH): Aria2Call<GlobalStat>


    companion object {
        const val PATH = "{path}"
        const val P = "path"
    }
}