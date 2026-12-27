package kot.gin.retrofit.common.retrofit.annotation

/**
 * 多个静态表单参数
 * @author BX-Gin
 * @since 2024/2/29 10:40
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class SFields(val value: Array<SField>)