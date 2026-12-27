package kot.gin.retrofit.response.config

/**
 * 头像信息
 * @property id 头像id
 * @property imgAddr 头像图片地址
 * @property sort 排序
 * @property status 状态
 * @property category 分类
 * @property skinId 皮肤id
 * @author hjg71
 * @since 2026/4/14 09:50
 */
class AvatarInfo {
    var id: Int = 0
    var imgAddr: String = ""
    var sort: Int = 0
    var status: Int = 0
    var category: Int = 0
    var skinId: Int = 0

    class P {
        var avatarList: List<AvatarInfo> = listOf()
    }
//    {
//        "id": 1,
//        "img_addr": "https://community-cdn.exiliumgf.com/prod/image/1714297190932.png",
//        "sort": 1,
//        "status": 0,
//        "category": 1,
//        "skin_id": 0
//    }
}