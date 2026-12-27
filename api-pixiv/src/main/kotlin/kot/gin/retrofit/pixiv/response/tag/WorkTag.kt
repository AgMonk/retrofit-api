package kot.gin.retrofit.pixiv.response.tag

import kot.gin.retrofit.pixiv.UnknownField

/**
 * 艺术作品标签
 * @author BX-Gin
 * @since 2025/2/7 10:39
 * @property deletable 是否可删除
 * @property locked 是否已锁定
 * @property tag 标签名
 * @property userId 添加该标签的用户ID
 * @property userName 添加该标签的用户名
 * @property translation 翻译(仅出现在绘画相关接口)
 * @constructor
 */
class WorkTag {
    var deletable = false
    var locked = false
    var tag = ""
    var userId: Int? = null
    var userName: String? = null
    var translation: UnknownField = null
}