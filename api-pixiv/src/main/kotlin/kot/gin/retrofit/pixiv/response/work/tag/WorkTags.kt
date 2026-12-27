package kot.gin.retrofit.pixiv.response.work.tag

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonCreator

/**
 * 作品标签对象，兼容快照和详情中的标签字段
 * @author Gin
 * @since 2025/2/9 01:27
 * @property tags 标签详情
 * @property authorId 作者id
 * @property writable 是否可修改
 * @property locked 是否锁定
 * @property simpleTags 标签列表(快照)
 */
@Suppress("MemberVisibilityCanBePrivate")
class WorkTags() {
    var simpleTags: List<String>? = null
    var authorId = 0
    var writable = false
    var tags: List<WorkTag>? = null

    @set:JsonAlias("isLocked")
    var locked = false

    @JsonCreator
    constructor(list: List<String>) : this() {
        simpleTags = list
    }
}