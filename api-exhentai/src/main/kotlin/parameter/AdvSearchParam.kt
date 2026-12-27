package kot.gin.retrofit.exhentai.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author BX-Gin
 * @since 2025/2/13 09:35
 */
data class AdvSearchParam(
    val deletedOnly: Boolean = false,
    val torrentOnly: Boolean = false,
) : PValue {
    override fun parameterValue(): String {
        val list = mutableListOf("1")
        if (torrentOnly) {
            list.add("f_sto=on")
        }
        if (deletedOnly) {
            list.add("f_sh=on")
        }

        return list.joinToString("&")
    }
}
