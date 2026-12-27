package kot.gin.retrofit.pixiv.response.work

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * @author bx002
 */
class LikeBody {
    /**
     * 操作之前是否已经喜欢该作品
     */
    @set:JsonAlias("is_liked")
    var liked = false
}