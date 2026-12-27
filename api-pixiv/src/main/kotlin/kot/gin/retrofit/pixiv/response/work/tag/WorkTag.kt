package kot.gin.retrofit.pixiv.response.work.tag

import kot.gin.retrofit.pixiv.response.TagTranslation

/**
 * @author Gin
 * @since 2025/2/9 01:32
 */
class WorkTag {
    var deletable = false
    var locked = false
    var tag = ""
    var translation: TagTranslation? = null
    var userId: Int? = null
    var userName: String? = null
}