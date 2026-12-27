package kot.gin.retrofit.pixiv.parameter.bookmark

import com.fasterxml.jackson.annotation.JsonProperty
import kot.gin.retrofit.pixiv.response.enums.Restrict

/**
 * 收藏参数
 * @author BX-Gin
 * @since 2025/2/6 16:13
 * @param restrict 是否公开
 * @param comment 备注
 * @param tags 标签
 * @constructor
 */
open class AddBookmarkParam private constructor(
    val restrict: Restrict = Restrict.PUBLIC,
    val comment: String = "",
    val tags: List<String> = listOf(),

    ) {
    /**
     * 绘画收藏参数
     * @param id: id
     * @param restrict 是否公开
     * @param comment 备注
     * @param tags 标签
     * @constructor
     */
    class Illust(
        @get:JsonProperty("illust_id")
        val id: Int,
        restrict: Restrict = Restrict.PUBLIC,
        comment: String = "",
        tags: List<String> = listOf(),
    ) : AddBookmarkParam(restrict, comment, tags)

    /**
     * 绘画收藏参数
     * @param id: id
     * @param restrict 是否公开
     * @param comment 备注
     * @param tags 标签
     * @constructor
     */
    class Novel(
        @get:JsonProperty("novel_id")
        val id: Int,
        restrict: Restrict = Restrict.PUBLIC,
        comment: String = "",
        tags: List<String> = listOf(),
    ) : AddBookmarkParam(restrict, comment, tags)
}