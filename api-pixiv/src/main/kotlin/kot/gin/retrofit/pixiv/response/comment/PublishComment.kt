package response.comment

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import kot.gin.retrofit.pixiv.response.setting.StampItem

/**
 * 发布评论的响应对象
 * @author Gin
 * @since 2025/2/9 18:24
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class PublishComment {
    var comment = ""
    var commentId = 0
    var parentId = false
    var stampId: StampItem? = null
    var userId = 0
    var userName = ""
}