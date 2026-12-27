package kot.gin.retrofit.pixiv.response.bookmark.tag

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 重命名收藏标签的进度
 * @author BX-Gin
 * @since 2024/2/29 15:20
 * @property estimatedSeconds 预计剩余秒数
 * @property inProgressTagNew 标签的新名称
 * @property inProgressTagOld 标签的旧名称
 * @property isInProgress 是否在处理进程中
 * @constructor
 */
class RenameTagProgress {
    var estimatedSeconds: Int? = null
    var inProgressTagNew: String? = null
    var inProgressTagOld: String? = null

    @set:JsonAlias("isInProgress")
    var isInProgress = false
}