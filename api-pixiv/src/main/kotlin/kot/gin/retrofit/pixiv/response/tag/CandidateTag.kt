package kot.gin.retrofit.pixiv.response.tag

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming

/**
 * 候选标签
 * @property illustCount 绘画中的使用次数
 * @property novelCount 小说中的使用次数
 * @property tagName 标签名
 * @property suggestType 推荐类型
 * @property totalCount 总次数
 * @constructor
 */
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
class CandidateTag {
    var illustCount: Int? = null
    var novelCount: Int? = null
    var tagName = ""
    var suggestType = ""
    var totalCount = 0

    class Body {
        var candidates = listOf<CandidateTag>()
    }
}