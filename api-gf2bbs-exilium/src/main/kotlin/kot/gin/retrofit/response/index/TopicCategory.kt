package kot.gin.retrofit.response.index

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 主题分类
 * @property id 分类ID
 * @property name 分类名称
 * @property topicLevel 分类主题等级
 * @property commentLevel 分类评论等级
 * @property isUnreal 分类是否为虚拟分类
 * @property viewNum 分类浏览量
 * @property canMove 分类是否可移动
 * @property canMoveIn 分类是否可移动进
 * @property sort 分类排序
 * @property img 分类图片
 * @property imgC 分类图片
 * @property hide 分类是否隐藏
 * @property discoverPage 分类是否为发现页分类
 * @property showFirst 分类是否显示在首页
 * @author hjg71
 * @since 2026/4/10 17:34
 */

class TopicCategory {
    var id: Int = 0
    var name: String = ""
    var topicLevel: List<Int> = listOf()
    var commentLevel: List<Int> = listOf()

    @set:JsonAlias("is_unreal")
    var isUnreal: Boolean = false
    var viewNum: Int = 0
    var canMove: Boolean = false
    var canMoveIn: Boolean = false
    var sort: Int = 0
    var img: String = ""
    var imgC: String = ""
    var hide: Boolean = false
    var discoverPage: Boolean = false
    var showFirst: Boolean = false

    class P {
        var list: List<TopicCategory> = listOf()
    }
}

// 响应范例
/* {
    "id": 100,
    "name": "关注",
    "topic_level": [
        0,
        0
    ],
    "comment_level": [
        0,
        0
    ],
    "is_unreal": 1,
    "view_num": 0,
    "can_move": false,
    "can_move_in": 0,
    "sort": 1,
    "img": "https://gf2-cn.cdn.sunborngame.com/website/official/bbs/gz.png",
    "img_c": "https://gf2-cn.cdn.sunborngame.com/website/official/bbs/gz_c.png",
    "hide": 0,
    "discover_page": 0,
    "show_first": 0
}*/