package kot.gin.retrofit.pixiv.response.work.illust

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * 动图的元数据
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2023/3/28 17:35
 */
class UgoiraMeta {
    @JsonAlias("mime_type")
    var mimeType = ""
    var originalSrc = ""
    var src = ""
    var frames: List<Frame> = listOf()

    class Frame {
        var delay: Int = 0
        var file = ""
    }
}
