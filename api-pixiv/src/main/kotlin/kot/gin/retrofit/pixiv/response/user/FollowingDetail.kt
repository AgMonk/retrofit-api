package kot.gin.retrofit.pixiv.response.user

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.enums.Restrict

/**
 * 关注用户详情
 * @author BX-Gin
 * @since 2025/2/7 14:33
 * @property userId 用户ID，整型值，默认为0。用于唯一标识一个用户。
 * @property userName 用户名，字符串类型，默认为空。描述用户的名称。
 * @property restrict 是否为公开关注
 * @property tags 未知字段，用于存储可能存在的额外信息。默认为null，表示默认情况下不包含额外信息。
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class FollowingDetail {
    var userId = 0
    var userName = ""
    var restrict = Restrict.PUBLIC
    var tags: UnknownField? = null
}
