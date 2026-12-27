package kot.gin.retrofit.aria2.enums

import com.fasterxml.jackson.annotation.JsonValue

/**
 * @author BX-Gin
 * @since 2025/2/19 17:22
 */
enum class Aria2TaskStatus {
    ACTIVE,
    WAITING,
    PAUSED,
    REMOVED,
    ERROR,
    COMPLETE,
    ;

    @JsonValue
    fun jsonValue() = name.lowercase()

}