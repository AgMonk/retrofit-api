package kot.gin.retrofit.aria2.enums

import kot.gin.retrofit.aria2.enums.Aria2TaskStatus.*
import kot.gin.retrofit.aria2.parameter.EmptyParam
import kot.gin.retrofit.aria2.parameter.RequestParam
import kot.gin.retrofit.aria2.parameter.method.*
import kot.gin.retrofit.aria2.parameter.request.Aria2Request
import kot.gin.retrofit.aria2.parameter.request.Aria2SubRequest
import java.util.*

/**
 * Aria2操作方法
 * - [文档](https://aria2.github.io/manual/en/html/aria2c.html#methods)
 * @author BX-Gin
 * @since 2025/2/19 14:54
 * @property name 方法名
 * @param P 参数类型
 * @constructor
 */
sealed class Aria2Method<P : RequestParam> {
    val name
        get() = "aria2.${this::class.java.simpleName.replaceFirstChar { it.lowercase() }}"

    /**
     * 构造操作请求
     * @param param 参数，部分操作类型有默认参数
     * @param id 请求ID
     * @return Aria2Request
     */
    fun toRequest(param: P? = null, id: String = UUID.randomUUID().toString()) = Aria2Request(this, param ?: defaultParam(), id)

    /**
     * 构造操作请求
     * @param gid 任务ID
     * @param id 请求ID
     * @return Aria2Request
     */
    fun toRequest(gid: String, id: String = UUID.randomUUID().toString()) = Aria2Request(this, SingleGidParam(gid), id)

    /**
     * 构造子请求
     * @param param P
     * @return Aria2SubRequest
     */
    fun toSubRequest(param: P? = null) = Aria2SubRequest(this, param ?: defaultParam())

    protected fun paramIsRequired(): Nothing = throw UnsupportedOperationException("param is required")

    /**
     * 默认参数
     * @return P
     */
    abstract fun defaultParam(): P

    /**
     * 查询任务，包含状态： [ACTIVE]
     */
    data object TellActive : Aria2Method<TellActiveParam>() {
        override fun defaultParam() = TellActiveParam()
    }

    /**
     * 查询任务，包含状态： [WAITING]、[PAUSED]
     */
    data object TellWaiting : Aria2Method<TellWaitingParam>() {
        override fun defaultParam() = TellWaitingParam()
    }

    /**
     * 查询任务，包含状态： [ERROR]、[COMPLETE]、[REMOVED]
     */
    data object TellStopped : Aria2Method<TellStoppedParam>() {
        override fun defaultParam() = TellStoppedParam()
    }

    /**
     * 查询单个任务信息
     */
    data object TellStatus : Aria2Method<TellStatusParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 添加常规下载任务
     */
    data object AddUri : Aria2Method<AddUriParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 移除
     * - 修改下载任务状态: [ACTIVE] -> [REMOVED]
     */
    data object Remove : Aria2Method<SingleGidParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 暂停
     * - 修改任务状态: [ACTIVE] -> [PAUSED]
     */
    data object Pause : Aria2Method<SingleGidParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 暂停所有任务
     * - 修改任务状态: [ACTIVE] -> [PAUSED]
     */
    data object PauseAll : Aria2Method<EmptyParam>() {
        override fun defaultParam() = EmptyParam()
    }

    /**
     * 开始
     * - 修改任务状态: [PAUSED] -> [ACTIVE]
     */
    data object Unpause : Aria2Method<SingleGidParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 开始所有任务
     * - 修改任务状态: [PAUSED] -> [ACTIVE]
     */
    data object UnpauseAll : Aria2Method<EmptyParam>() {
        override fun defaultParam() = EmptyParam()
    }

    /**
     * 删除任务
     * - 要求任务状态为: [COMPLETE] , [REMOVED] , [ERROR]
     */
    data object RemoveDownloadResult : Aria2Method<SingleGidParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 查询任务选项
     */
    data object GetOption : Aria2Method<SingleGidParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 修改等待队列中任务位置
     */
    data object ChangePosition : Aria2Method<ChangePositionParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 修改任务选项
     */
    data object ChangeOption : Aria2Method<ChangeOptionParam>() {
        override fun defaultParam() = paramIsRequired()
    }

    /**
     * 查询全局统计信息
     */
    data object GetGlobalStat : Aria2Method<EmptyParam>() {
        override fun defaultParam() = EmptyParam()
    }

    /**
     * 清空所有停止任务， 任务状态为: [COMPLETE] , [REMOVED] , [ERROR]
     */
    data object PurgeDownloadResult : Aria2Method<EmptyParam>() {
        override fun defaultParam() = EmptyParam()
    }


}