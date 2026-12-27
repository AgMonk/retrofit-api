package kot.gin.retrofit.pixiv.response.setting

import okhttp3.ResponseBody

/**
 * 账号设置数据
 * @author BX-Gin
 * @since 2025/2/6 14:25
 */
class AccountSetting {
    var token = ""


    companion object {
        val TOKEN_PATTERN = "token.+?([a-f0-9]{32})".toPattern()
    }

    /**
     * 转换器
     */
    object Converter : retrofit2.Converter<ResponseBody, AccountSetting> {
        override fun convert(responseBody: ResponseBody): AccountSetting? {
            // 解析HTML代码
            val html = responseBody.string()
            // 查找 script
            return TOKEN_PATTERN.matcher(html).takeIf { it.find() }?.let {
                AccountSetting().apply {
                    this.token = it.group(1)
                }
            }
        }
    }
}