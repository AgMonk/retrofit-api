package kot.gin.retrofit.iwara.response.user

import kot.gin.retrofit.common.retrofit.UnknownField
import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * @author BX-Gin
 * @since 2025/2/18 12:05
 */
class UserHeader {
    var animatedPreview: Boolean = false
    var duration: UnknownField = null
    var height = 0
    var id = ""
    var mime = ""
    var name = ""
    var numThumbnails: Int? = null
    var path = ""
    var size = 0
    var type = ""
    var width = 0

    var createdAt by Zdt()
    var updatedAt by Zdt()
}