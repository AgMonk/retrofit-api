package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 小说的写作语言
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/11/16 14:43
 */
enum class NovelLanguage(private val value: String) : PValue {
    /**
     * 简中
     */
    ZH_CN("zh-cn"),

    /**
     * 繁中
     */
    ZH_TW("zh-tw"),

    /**
     * 英文
     */
    EN("en"),

    /**
     * 日文
     */
    JP("ja"),

    /**
     * 韩文
     */
    KO("ko"),

    /**
     * 其他
     */
    OTHER("other"),
    ;

    override fun parameterValue() = value

    @JsonValue
    fun jsonValue() = value
}
