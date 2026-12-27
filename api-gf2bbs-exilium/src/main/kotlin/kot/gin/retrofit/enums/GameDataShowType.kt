package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue

/**
 * @author Gin
 * @since 2026/4/12 15:24
 */
enum class GameDataShowType(@JsonValue val value: Int,val description: String) {
    BASE(1, "基础资料"),
    HERO(2, "人形展示"),
    STAGE(3, "游戏战绩"),
    THEME(4, "主题活动"),
}