package kot.gin.retrofit.common.retrofit.converter

/**
 * 实现该接口的类对象，在作为 retrofit 接口的参数时的序列化方法，生效范围见：[retrofit2.Converter] 的 stringConverter 方法
 * @author BX-Gin
 * @since 2025/2/5 12:00
 */
interface PValue {
    /**
     * 作为接口参数时的序列化方法
     * @return String?
     */
    fun parameterValue(): String?

    /**
     * 转换器单例
     * @constructor
     */
    object Converter : retrofit2.Converter<PValue, String> {
        override fun convert(p0: PValue) = p0.parameterValue()
    }
}