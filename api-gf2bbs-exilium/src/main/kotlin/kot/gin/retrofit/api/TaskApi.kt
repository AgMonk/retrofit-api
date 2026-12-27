package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.task.ScoreRecordForm
import kot.gin.retrofit.parameter.task.SignInHistoryForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.base.PageData
import kot.gin.retrofit.response.task.ScoreLog
import kot.gin.retrofit.response.task.ScoreRecord
import kot.gin.retrofit.response.task.SignInHistory
import kot.gin.retrofit.response.task.SignInRecord
import kot.gin.retrofit.response.task.TaskInfo
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * 任务相关接口, 包括：每日签到、补签、签到面板数据、领取记录、任务列表、积分日志
 *
 * 2026/12/01 签到协议改版:
 * - 移除 get_current_sign_in_status / get_month_sign_in_status, 由 [signInRecord] 统一返回 normal + limited 双日历
 * - 每日签到入口变更为 [commonSignIn], 旧端点 [signIn] 服务端仍存活但前端已停止调用
 * - 领取记录变更为 [signInHistory] 游标分页
 * @author hjg71
 * @since 2026/4/10 13:32
 */
interface TaskApi {

    /**
     * 每日签到(现行端点)
     */
    @POST("/community/task/common_sign_in")
    fun commonSignIn(): GF2Call<Void>

    /**
     * 每日签到(旧端点, 前端已停止调用, 保留兼容)
     */
    @POST("/community/task/sign_in")
    fun signIn(): GF2Call<Void>

    /**
     * 补签, 消耗积分
     */
    @POST("/community/task/sign_in_repair")
    fun signInRepair(): GF2Call<Void>

    /**
     * 签到面板数据, 一次返回普通/限定双日历、积分、服务器日期与推荐主题
     */
    @POST("/community/task/sign_in_record")
    fun signInRecord(): GF2Call<SignInRecord>

    /**
     * 签到领取记录, 游标分页
     */
    @POST("/community/task/sign_in_history")
    fun signInHistory(@Body form: SignInHistoryForm = SignInHistoryForm()): GF2Call<SignInHistory>

    /**
     * 查询当前任务列表
     */
    @GET("/community/task/get_current_task_list")
    fun getCurrentTaskList(): GF2Call<TaskInfo.Body>

    /**
     * 查询积分变动记录（2026/12 官方现行接口，游标分页）
     */
    @POST("/community/member/score_record")
    fun scoreRecord(@Body form: ScoreRecordForm = ScoreRecordForm()): GF2Call<ScoreRecord.ListBody>

    /**
     * 上报已添加桌面快捷方式（用于完成“增加桌面快捷方式”任务）
     */
    @POST("/community/set_desktop")
    fun setDesktop(): GF2Call<Void>

    /**
     * 查询积分日志（旧接口，官方前端已改用 [scoreRecord]，保留兼容）
     */
    @GET("/community/member/score_log")
    fun scoreLog(
        @Query("page_num") page: Int = 1,
        @Query("page_size") size: Int = 20,
    ): GF2Call<PageData<ScoreLog>>
}
