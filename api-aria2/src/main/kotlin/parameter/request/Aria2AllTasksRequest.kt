package kot.gin.retrofit.aria2.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method.*
import kot.gin.retrofit.aria2.parameter.method.TellActiveParam
import kot.gin.retrofit.aria2.parameter.method.TellStoppedParam
import kot.gin.retrofit.aria2.parameter.method.TellWaitingParam
import java.util.*

/**
 * 查询所有任务参数
 * @author BX-Gin
 * @since 2025/2/22 16:17
 */
class Aria2AllTasksRequest(
    keys: List<String>? = null,
    num: Int = 1000,
    id: String = UUID.randomUUID().toString(),
) : Aria2MultiCallRequest(
    params = listOf(
        TellActive.toSubRequest(TellActiveParam(keys = keys)),
        TellWaiting.toSubRequest(TellWaitingParam(num = num, keys = keys)),
        TellStopped.toSubRequest(TellStoppedParam(num = num, keys = keys)),
    ),
    id = id
)