package kot.gin.retrofit.pixiv.parameter.bookmark

/**
 * 修改收藏标签的参数
 * @author BX-Gin
 * @since 2024/2/29 15:30
 */
data class RenameTagParam(
    val oldTagName: String,
    val newTagName: String,
)