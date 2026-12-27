package kot.gin.retrofit.pixiv.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 收藏可见性
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/11/17 17:33
 */
enum class PixivRest : PValue {
    /**
     * 公开的
     */
    SHOW,

    /**
     * 不公开的
     */
    HIDE,

    ;

    override fun parameterValue() = name.lowercase()
}
