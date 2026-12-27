package kot.gin.retrofit.response.publish

/**
 * 表情列表项
 * @property id 表情id
 * @property urlPath 表情图片路径
 * @property urlDesc 描述
 * @author hjg71
 * @since 2026/4/16 08:53
 */
class EmojiItem {
    var id: Int = 0
    var urlPath: String = ""
    var urlDesc: String = ""

    // 响应范例
    //{
    //                        "id": 527,
    //                        "url_path": "https://community-cdn.exiliumgf.com/prod/image/1775529330962.png",
    //                        "url_desc": "笑"
    //                    }
}