package kot.gin.retrofit.response.strategy

import kot.gin.retrofit.enums.StrategyModuleType

/**
 * 攻略分组
 * @author Gin
 * @since 2026/4/11 22:18
 * @property createTime 创建时间
 * @property desc 分组描述
 * @property id 分组ID
 * @property sort 分组排序
 * @property title 分组标题
 * @property type 模块类型
 */

class StrategyGroup {
    var createTime: Int = 0
    var desc: String = ""
    var id: Int = 0
    var sort: Int = 0
    var title: String = ""
    var type: StrategyModuleType = StrategyModuleType.SINGLE
    var modules : List<StrategyModule> = listOf()

    class P{
        var list: List<StrategyGroup> = listOf()
    }
}


// 响应范例
/*
{
    "id": 208,
    "name": "镜像冗余",
    "sort": 116,
    "sub_strategy": [
    {
        "id": 213,
        "name": "索普",
        "sort": 154
    },
    {
        "id": 209,
        "name": "版本内容",
        "sort": 155
    },
    {
        "id": 210,
        "name": "OTs-14",
        "sort": 156
    },
    {
        "id": 212,
        "name": "纳美西丝·衍光",
        "sort": 157
    }
    ]
}*/
