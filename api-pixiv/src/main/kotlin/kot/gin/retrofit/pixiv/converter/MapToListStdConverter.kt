package kot.gin.retrofit.pixiv.converter

import com.fasterxml.jackson.databind.util.StdConverter

/**
 * 将Map的Values转换为List，并过滤掉null值
 * @author BX-Gin
 * @since 2025/2/8 10:46
 */
open class MapToListStdConverter<T> : StdConverter<Map<String, T>, List<T>>() {
    override fun convert(p0: Map<String, T>?) = p0?.values?.filterNotNull()?.toList()
}