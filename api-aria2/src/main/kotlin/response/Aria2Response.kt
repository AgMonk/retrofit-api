package kot.gin.retrofit.aria2.response

import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import kot.gin.retrofit.aria2.exception.Aria2Exception
import kot.gin.retrofit.common.jackson.utils.JacksonUtils

/**
 *  Aria2响应
 * @author BX-Gin
 * @since 2025/2/19 14:59
 */
class Aria2Response<T> {
    var id = ""
    var jsonrpc = "2.0"
    var result: T? = null
    var error: Aria2Exception? = null

    /**
     * 读取响应结果，用于 multiCall 或 通用请求方法
     * @param T Any
     * @param index Int
     * @param clazz Class<T>
     * @return T?
     */
    fun <T : Any> readResult(index: Int, clazz: Class<T>, objectMapper: ObjectMapper = JacksonUtils.defaultMapper()): T? {
        val item = (result as? List<*>)?.get(index) ?: return null
        val json = objectMapper.writeValueAsString(item)
        return objectMapper.readValue(json, clazz)
    }

    /**
     * 读取响应结果，用于 multiCall 或 通用请求方法
     * @param T Any
     * @param index Int
     * @param clazz Class<T>
     * @return T?
     */
    fun <T : Any> readResult(index: Int, typeReference: TypeReference<T>, objectMapper: ObjectMapper = JacksonUtils.defaultMapper()): T? {
        val item = (result as? List<*>)?.get(index) ?: return null
        val json = objectMapper.writeValueAsString(item)
        return objectMapper.readValue(json, typeReference)
    }
}