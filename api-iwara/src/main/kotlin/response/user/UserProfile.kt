package kot.gin.retrofit.iwara.response.user

import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * @author BX-Gin
 * @since 2025/2/18 12:04
 */
class UserProfile {
    var createdAt by Zdt()
    var updatedAt by Zdt()
    var header: UserHeader? = null
    var body = ""
    var user: IwaraUser? = null
}