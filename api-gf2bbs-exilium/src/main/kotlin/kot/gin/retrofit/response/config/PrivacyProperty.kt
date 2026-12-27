package kot.gin.retrofit.response.config

/**
 * 隐私设置
 * @author hjg71
 * @since 2026/4/14 09:43
 */
class PrivacyProperty {
    var type: Int = 0
    var name: String = ""
    var show: Boolean = false

    class P {
        var privacy: List<PrivacyProperty> = listOf()
    }

//    {
//        "type": 1,
//        "name": "展示我的粉丝列表",
//        "show": true
//    }
}