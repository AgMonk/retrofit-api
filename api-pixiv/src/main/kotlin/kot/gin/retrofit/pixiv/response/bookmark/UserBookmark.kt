package kot.gin.retrofit.pixiv.response.bookmark

import kot.gin.retrofit.pixiv.UnknownField

/**
 * 用户收藏的作品
 * @author BX-Gin
 * @since 2024/2/29 16:04
 * @param T 作品信息类型
 * @property bookmarkTags 收藏标签,  key = 收藏id，value = 收藏标签
 * @property total 作品总数
 * @property works 作品信息列表
 * @constructor
 */
class UserBookmark<T> {
    var bookmarkTags: LinkedHashMap<Long, List<String>>? = null
    var total = 0
    var works: List<T>? = null

    var zoneConfig: UnknownField = null
    var extraData: UnknownField = null
}