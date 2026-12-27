package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 表情贴图
 * -  [图片地址测试](https://s.pximg.net/common/images/stamp/generated-stamps/101_s.jpg)
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/10/17 14:13
 */
enum class PixivStamp(@JsonValue val id: Int) : PValue {
    S_101(101),
    S_102(102),
    S_103(103),
    S_104(104),
    S_105(105),
    S_106(106),
    S_107(107),
    S_108(108),
    S_109(109),
    S_110(110),
    S_201(201),
    S_202(202),
    S_203(203),
    S_204(204),
    S_205(205),
    S_206(206),
    S_207(207),
    S_208(208),
    S_209(209),
    S_210(210),
    S_301(301),
    S_302(302),
    S_303(303),
    S_304(304),
    S_305(305),
    S_306(306),
    S_307(307),
    S_308(308),
    S_309(309),
    S_310(310),
    S_401(401),
    S_402(402),
    S_403(403),
    S_404(404),
    S_405(405),
    S_406(406),
    S_407(407),
    S_408(408),
    S_409(409),
    S_410(410),
    ;

    /**
     * 表情图对应的图片地址
     */
    fun getUrl() = "https://s.pximg.net/common/images/stamp/generated-stamps/${id}_s.jpg"
    override fun parameterValue() = id.toString()
}
