package kot.gin.retrofit.pixiv.parameter.bookmark

/**
 * 批量修改收藏作品公开性参数
 * @author BX-Gin
 * @since 2024/2/29 17:01
 */
data class RestrictBookmarkParam(
    val bookmarkIds: Set<Long>,
    val bookmarkRestrict: BookmarkRestrict,
)