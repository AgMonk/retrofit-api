package kot.gin.retrofit.pixiv.parameter.bookmark

/**
 * 批量删除收藏参数
 * @author bx002
 * @since 2024/2/19 14:31
 */
data class RemoveBookmarkParam(
    var bookmarkIds: Set<Long>,
)