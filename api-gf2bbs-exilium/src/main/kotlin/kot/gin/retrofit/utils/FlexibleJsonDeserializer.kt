package kot.gin.retrofit.utils

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.JsonNode

/**
 * 兼容后端字段类型不一致的反序列化器：
 * - 布尔 false 与空字符串都按“无值”处理
 */
class FlexibleStringDeserializer : JsonDeserializer<String>() {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): String {
        val node: JsonNode? = p.codec.readTree(p)
        return when {
            node == null || node.isNull -> ""
            node.isBoolean -> if (node.asBoolean()) "true" else ""
            else -> node.asText()
        }
    }
}

/**
 * 兼容后端字段类型不一致的反序列化器：
 * - 空字符串、null 按 0 处理，数字字符串按整数解析
 */
class FlexibleIntDeserializer : JsonDeserializer<Int>() {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Int {
        val node: JsonNode? = p.codec.readTree(p)
        return when {
            node == null || node.isNull -> 0
            node.isNumber -> node.asInt()
            node.isBoolean -> if (node.asBoolean()) 1 else 0
            else -> node.asText().trim().toIntOrNull() ?: 0
        }
    }
}