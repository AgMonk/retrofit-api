package kot.gin.retrofit.aria2.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method
import kot.gin.retrofit.aria2.parameter.method.TellStatusParam
import java.util.*

/**
 * @author BX-Gin
 * @since 2025/2/22 16:42
 */
class Aria2MultiStatusRequest(
    gidList: List<String>,
    keys: List<String>? = null,
    id: String = UUID.randomUUID().toString(),
) : Aria2MultiCallRequest(
    params = gidList.map { gid -> Aria2Method.TellStatus.toSubRequest(TellStatusParam(gid, keys)) },
    id = id,
)