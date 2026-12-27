package kot.gin.retrofit.pixiv.response.recommend

/**
 * 推荐作品初始化数据
 * @property details 推荐详情, key 为作品id
 * @property nextIds 剩余推荐作品id
 * @constructor
 */
class RecommendInitBody : RecommendBody() {
    var details: LinkedHashMap<Int, RecommendDetail>? = null
    var nextIds: List<Long>? = null
}