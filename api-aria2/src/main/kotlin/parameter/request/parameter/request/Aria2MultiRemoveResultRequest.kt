package kot.gin.retrofit.aria2.parameter.request.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method
import kot.gin.retrofit.aria2.parameter.method.SingleGidParam
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiCallRequest
import java.util.*

/**
 * 批量移除任务请求
 * @author BX-Gin
 * @since 2025/2/22 16:54
 */
class Aria2MultiRemoveResultRequest(
    params: List<String>,
    id: String = UUID.randomUUID().toString(),
) : Aria2MultiCallRequest(
    params = params.map { Aria2Method.RemoveDownloadResult.toSubRequest(SingleGidParam(it)) },
    id = id
)