package kot.gin.retrofit.iwara.response.user

import kot.gin.retrofit.common.retrofit.UnknownField
import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * 用户头像
 * @author BX-Gin
 * @since 2025/2/18 10:00
 */
class UserAvatar {
    var animatedPreview: Boolean = false
    var createdAt by Zdt()
    var duration: UnknownField = null
    var height: Int = 0
    var id: String = ""
    var mime: String = ""
    var name: String = ""
    var numThumbnails: Int? = null
    var path: String = ""
    var size: Int = 0
    var type: String = ""
    var updatedAt by Zdt()
    var width: Int = 0

    val url
        get() = "https://i.iwara.tv/image/avatar/$id/$name"
}