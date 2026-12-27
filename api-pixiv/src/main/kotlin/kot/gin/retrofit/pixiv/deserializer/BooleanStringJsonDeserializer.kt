package kot.gin.retrofit.pixiv.deserializer

import com.fasterxml.jackson.core.JsonParser

/**
 * @author BX-Gin
 * @since 2025/2/10 10:38
 */
class BooleanStringJsonDeserializer : BooleanJsonDeserializer<String?>() {
    override fun transform(text: String, jsonParser: JsonParser) = text
}