package kot.gin.retrofit.pixiv.response.result

import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.response.recommend.RecommendDetail

/**
 * 发现结果
 * @author Gin
 * @since 2025/2/9 00:15
 * @property tagTranslation 标签翻译
 * @property thumbnails 快照
 * @property recommendNovelDetails 推荐小说详情
 * @property recommendedNovelIds 推荐小说id
 * @property recommendedIllusts 推荐画作
 */
class DiscoveryResult : WorkResult() {
    var recommendNovelDetails: LinkedHashMap<Int, RecommendDetail>? = null
    var recommendedNovelIds: List<Int>? = null
    var recommendedIllusts: UnknownField = null
}