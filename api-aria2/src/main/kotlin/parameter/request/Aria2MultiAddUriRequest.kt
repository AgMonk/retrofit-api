package kot.gin.retrofit.aria2.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method
import kot.gin.retrofit.aria2.parameter.method.AddUriParam
import java.util.*

/**
 * @author BX-Gin
 * @since 2025/2/22 16:54
 */
class Aria2MultiAddUriRequest(
    params: List<AddUriParam>,
    id: String = UUID.randomUUID().toString(),
) : Aria2MultiCallRequest(
    params = params.map { Aria2Method.AddUri.toSubRequest(it) },
    id = id
)