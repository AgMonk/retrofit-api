package kot.gin.retrofit.response.publish

/**
 * 表情组
 * @property classifyId 分类ID
 * @property imgAddr 封面图片地址
 * @property emojiList 表情列表
 * @author hjg71
 * @since 2026/4/16 08:52
 */
class EmojiGroup {
    var classifyId: Int = 0
    var imgAddr: String = ""
    var emojiList: List<EmojiItem> = listOf()

    class P {
        var list: List<EmojiGroup> = listOf()
    }


    // 响应范例
    //  {
    //                "classify_id": 61,
    //                "img_addr": "https://community-cdn.exiliumgf.com/prod/image/1775529151710.png",
    //                "emoji_list": [
    //                    {
    //                        "id": 527,
    //                        "url_path": "https://community-cdn.exiliumgf.com/prod/image/1775529330962.png",
    //                        "url_desc": "笑"
    //                    }
    //                ]
    //            }
}