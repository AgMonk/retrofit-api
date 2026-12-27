package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

/**
 * @author BX-Gin
 * @since 2025/2/6 17:57
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class IllustIdParam(val illustId: Int)
