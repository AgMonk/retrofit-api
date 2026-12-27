package kot.gin.retrofit.common.retrofit.annotation

/**
 * 单个静态地址栏查询参数
 * @param key 字段名
 * @param value 字段值
 * @constructor
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class SQuery(val key: String, val value: String)