package kot.gin.retrofit.pixiv.response.tag

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 作品的标签信息
 * @author bx002
 * @since 2024/2/18 15:16
 * @property authorId 作者ID
 * @property isLocked 是否锁定
 * @property tags 标签列表
 * @property writable 是否可编辑（添加、删除）
 * @property success 添加标签是否成功
 * @constructor
 */
class WorkTagBody {
    var authorId = 0

    @set:JsonAlias("isLocked")
    var locked = false
    var tags: List<WorkTag> = listOf()
    var writable = false
    var success: Boolean? = null
}