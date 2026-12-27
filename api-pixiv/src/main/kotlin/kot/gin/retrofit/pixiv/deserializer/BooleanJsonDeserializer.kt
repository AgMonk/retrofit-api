package kot.gin.retrofit.pixiv.deserializer

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer

/**
 * @author BX-Gin
 * @since 2025/2/10 11:16
 */
abstract class BooleanJsonDeserializer<T> : JsonDeserializer<T?>() {
    abstract fun transform(text: String, jsonParser: JsonParser): T

    override fun deserialize(jsonParser: JsonParser?, p1: DeserializationContext?): T? {
        val text = jsonParser?.text ?: return null
        return if (text.equals("false", true)) null else transform(text, jsonParser)
    }
}