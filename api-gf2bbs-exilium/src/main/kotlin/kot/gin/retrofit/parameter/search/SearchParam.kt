package kot.gin.retrofit.parameter.search

import kot.gin.retrofit.enums.TopicSortType
import kot.gin.retrofit.parameter.base.PageParam

/**
 * 搜索参数
 * @param searchType 搜索类型 1：帖子 2：用户 3：话题
 * @param content 搜索关键字
 * @author Gin
 * @since 2026/4/11 17:12
 */

sealed class SearchParam private constructor(
    page: Int = 1,
    size: Int = 10,
    val searchType: Int,
    val content: String,
) : PageParam(page, size) {

    /**
     * 主题搜索参数
     * @param categoryId 分类id, 0: 综合, 目前还可搜索: 攻略，同人，世界观；猜测应当是非虚拟版面都可以搜索
     */
     class Topic(
        content: String,
        val categoryId: Int = 0,
        val sortType: TopicSortType = TopicSortType.DEFAULT,
        page: Int = 1,
        size: Int = 10,
    ) : SearchParam(page, size, 1, content)

    class User(
        content: String,
        page: Int = 1,
        size: Int = 10,
        val sortType: Int = 1,
        val categoryId: Int = 0,
    ) : SearchParam(page, size, 2, content)

    class Theme(
        content: String,
        page: Int = 1,
        size: Int = 10,
        val sortType: Int = 1,
        val categoryId: Int = 0,
    ) : SearchParam(page, size, 3, content)

}
