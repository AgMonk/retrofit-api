package kot.gin.retrofit.pixiv.response.recommend

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.jackson.utils.JacksonUtils

/**
 * 推荐详情
 * @author BX-Gin
 * @since 2025/2/7 09:28
 * @property banditInfo String?
 * @property methods 推荐方法
 * @property recommendListId 推荐列表ID
 * @property score 推荐分
 * @property seedIds 种子ID
 * @property position 作品位置
 * @property illustId 绘画ID
 * @constructor
 */

@Suppress("MemberVisibilityCanBePrivate")
class RecommendDetail() {
    var position: Int? = null
    var banditInfo: String? = null
    var recommendListId: String? = null
    var illustId: Int? = null

    @set:JsonAlias("recommendScore")
    var score = 0.0

    @set:JsonAlias("seedIllustIds", "seed_novel_ids")
    var seedIds: List<Long> = listOf()

    @set:JsonAlias("recommendMethods")
    var methods: List<String> = listOf()

    constructor(string: String) : this() {
        val that = JacksonUtils.defaultMapper().readValue(string, RecommendDetail::class.java)
        this.banditInfo = that.banditInfo
        this.methods = that.methods
        this.recommendListId = that.recommendListId
        this.score = that.score
        this.seedIds = that.seedIds
        this.position = that.position
    }
}