package kot.gin.retrofit.common.retrofit.converter

import retrofit2.Converter
import retrofit2.Retrofit
import java.lang.reflect.Type

/**
 * 转换器工厂
 * @author BX-Gin
 * @since 2025/2/5 12:09
 */
class ConverterFactory : Converter.Factory() {
    override fun stringConverter(type: Type, annotations: Array<out Annotation>, retrofit: Retrofit): Converter<*, String>? {
        if (type is Class<*> && type.interfaces.any { clazz -> clazz == PValue::class.java }) {
            return PValue.Converter
        }
        return super.stringConverter(type, annotations, retrofit)
    }
}