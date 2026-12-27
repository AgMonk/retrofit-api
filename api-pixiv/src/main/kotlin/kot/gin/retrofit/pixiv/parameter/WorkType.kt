package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue
import retrofit2.http.Path

/**
 * 艺术作品类型，作为 [Path] 参数使用
 * @author BX-Gin
 * @since 2024/2/29 14:37
 */
enum class WorkType : PValue {
    /**
     * 绘画
     */
    ILLUST,

    /**
     * 小说
     */
    NOVEL,
    ;

    override fun parameterValue() = name.lowercase()

    @JsonValue
    fun jsonValue() = name.lowercase()
}