package kot.gin.retrofit.response.search

/**
 * 热搜词
 * @author Gin
 * @since 2026/4/11 17:04
 */

class HotWord {
    val id: Int = 0
    val word: String = ""
    val sort: Int = 0

    class P{
        val list: List<HotWord> = emptyList()
    }
}

// 响应范例
/*
{
    "id": 55,
    "word": "索普",
    "sort": 51
}*/
