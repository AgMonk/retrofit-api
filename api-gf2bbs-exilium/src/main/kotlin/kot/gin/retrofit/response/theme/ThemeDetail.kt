package kot.gin.retrofit.response.theme

/**
 * 话题详情
 * @property desc 描述
 * @property discussNum 讨论数量
 * @property id 话题id
 * @property name 名称
 * @property showPic 图片
 * @property viewNum 浏览数量
 * @author Gin
 * @since 2026/4/12 01:06
 */

class ThemeDetail {
    var desc: String = ""
    var discussNum: Int = 0
    var id: Int? = null
    var name: String = ""
    var showPic: String = ""
    var viewNum: Int = 0


    class S {
        var themeInfo: ThemeDetail = ThemeDetail()
    }


    class P {
        var themeList: List<ThemeDetail> = listOf()
    }
}

// 响应范例
/*
{
    "desc": "亲爱的指挥官，精英人形「六分仪」2月24日正式上线，欢迎指挥官参与讨论！",
    "discuss_num": 580,
    "id": 112,
    "name": "六分仪讨论",
    "show_pic": "https://community-cdn.exiliumgf.com/prod/image/1771903963953.png",
    "view_num": 30547
}*/
