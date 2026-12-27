package kot.gin.retrofit.pixiv.parameter.bookmark

import com.fasterxml.jackson.annotation.JsonValue

/**
 * 收藏是否公开
 * @author bx002
 * @since 2024/2/19 14:32
 */
enum class BookmarkRestrict {
    /**
     * 公开的
     */
    PUBLIC,

    /**
     * 私有的
     */
    PRIVATE,
    ;


    @JsonValue
    fun jsonValue() = name.lowercase()
}