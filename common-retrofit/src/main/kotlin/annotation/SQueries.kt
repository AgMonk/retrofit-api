package kot.gin.retrofit.common.retrofit.annotation


/**
 * 多个静态地址栏查询参数
 * @author BX-Gin
 * @since 2024/2/29 10:40
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class SQueries(val value: Array<SQuery>)