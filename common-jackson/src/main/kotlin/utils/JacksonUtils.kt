package kot.gin.retrofit.common.jackson.utils

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule

/**
 * Jackson工具类
 * @author BX-Gin
 * @since 2025/2/5 11:10
 */
class JacksonUtils {
    companion object {
        /**
         * 默认Mapper
         * @return ObjectMapper
         */
        fun defaultMapper(): ObjectMapper = ObjectMapper()
            // 美化输出
            .enable(SerializationFeature.INDENT_OUTPUT)
            // 将空数组解析为 null
            .enable(DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT)
            // 将空字符串解析为 null
            .enable(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)
            // 字段排序
            .enable(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS)
            // 无视未知字段
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            // 支持 ZonedDateTime
            .registerModule(JavaTimeModule())

        /**
         * 使用mapper输出一个对象
         * @receiver Any?
         * @param key 对象的名称
         * @param objectMapper ObjectMapper
         * @return Unit
         */
        fun Any?.printJson(key: String? = null, objectMapper: ObjectMapper = defaultMapper()) {
            val sb = StringBuilder(key?.let { "$it = \n" } ?: "")
            sb.append(
                if (this == null) {
                    "<null>"
                } else if (this == "") {
                    "<empty string>"
                } else {
                    objectMapper.writeValueAsString(this)
                }
            )
            println(sb.toString())
        }
    }
}
