package kot.gin.retrofit.pixiv.response.setting

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 表情贴图
 * -  [图片地址测试](https://s.pximg.net/common/images/stamp/generated-stamps/101_s.jpg)
 * @author BX-Gin
 * @since 2025/2/10 17:15
 * @property id ID
 * @property url 图片地址
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class StampItem() : PValue {
    @JsonValue
    var id: Int = 0
    val url: String
        get() = "https://s.pximg.net/common/images/stamp/generated-stamps/${id}_s.jpg"

    @JsonCreator
    constructor(id: Int) : this() {
        this.id = id
    }

    override fun parameterValue() = id.toString()
}