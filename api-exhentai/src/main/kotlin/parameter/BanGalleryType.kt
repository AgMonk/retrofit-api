package kot.gin.retrofit.exhentai.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue
import kot.gin.retrofit.exhentai.enums.GalleryType

/**
 * @author BX-Gin
 * @since 2025/2/12 17:49
 */
class GalleryTypes(private val types: List<GalleryType> = listOf()) : PValue {
    override fun parameterValue(): String = types.sumOf { it.value }.toString()
}