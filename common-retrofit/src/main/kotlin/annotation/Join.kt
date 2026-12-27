package kot.gin.retrofit.common.retrofit.annotation

/**
 * 使用该注解时, 将集合元素的该字段替换为 使用value 做分隔符连接
 * @author BX-Gin
 * @since 2024/3/13 11:39
 */
@Target(AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
annotation class Join(val value: String = ",")