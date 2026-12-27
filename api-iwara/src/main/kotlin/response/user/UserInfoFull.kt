package kot.gin.retrofit.iwara.response.user

import kot.gin.retrofit.iwara.response.tag.IwaraTag

/**
 * @author BX-Gin
 * @since 2025/2/18 09:39
 */
class UserInfoFull {
    var balance = 0
    var notifications = Notifications()
    var profile = UserProfile()
    var tagBlacklist: List<IwaraTag> = listOf()
    var user = IwaraUser()

    class Notifications {
        var comment = false
        var mention = false
        var reply = false
    }
}