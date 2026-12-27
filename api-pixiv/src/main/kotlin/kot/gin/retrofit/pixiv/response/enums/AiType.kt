package kot.gin.retrofit.pixiv.response.enums

/**
 * @author BX-Gin
 * @since 2025/2/5 17:52
 */
enum class AiType {
    /**
     * AI选项上线前的作品
     */
    RAW,

    /**
     * 作者声明为非AI
     */
    NOT_AI,

    /**
     * 作者声明为AI
     */
    IS_AI
}