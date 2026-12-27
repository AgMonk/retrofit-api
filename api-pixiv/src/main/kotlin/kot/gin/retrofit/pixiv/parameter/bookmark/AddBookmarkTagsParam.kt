package kot.gin.retrofit.pixiv.parameter.bookmark

/**
 * 批量添加收藏标签参数
 * @author BX-Gin
 * @since 2024/2/29 17:01
 * @param bookmarkIds 收藏ID
 * @param tags 标签
 * @constructor
 */
data class AddBookmarkTagsParam(val bookmarkIds: Set<Long>, val tags: Set<String>)