package kot.gin.retrofit.response.base

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 统一响应结果
 * @property code 状态码，0 = 成功
 * @property message 错误信息
 * @property data 数据
 * @author hjg71
 * @since 2026/4/9 14:46
 */
class GF2Res<T> {
    @set:JsonAlias("Code")
    var code: Int = 0

    @set:JsonAlias("Message")
    var message: String? = null

    var data: T? = null
}