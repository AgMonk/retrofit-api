package kot.gin.retrofit.response.theme

/**
 * @author Gin
 * @since 2026/5/28 23:24
 * @property active 是否活动话题
 */
class ThemeSearch {
    var active: Boolean = false
    var coverImg: String = ""
    var desc: String = ""
    var discussNum: Int = 0
    var id: Int = 0
    var name: String = ""
    var sort: Int = 0
    var viewNum: Int = 0
}

// 响应范例
/*
* {
    "active": false,
    "cover_img": "https://community.cdn.sunborngame.com/prod/image/1727264756262.png",
    "desc": "《少女前线2：追放》×百度地图可露凯导航语音正式上线！百度地图APP搜索“少前2追放”即可使用。参与#和可露凯去旅行话题互动，有机会获得联动限定周边——可露凯Q版亚克力立牌！",
    "discuss_num": 489,
    "id": 18,
    "name": "和可露凯去旅行",
    "sort": 113,
    "view_num": 52660
}
*
* */