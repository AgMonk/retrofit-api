package kot.gin.retrofit.pixiv.response.work

import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import kot.gin.retrofit.pixiv.deserializer.UserWorkJsonDeserializer
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * 用户作品
 * @author BX-Gin
 * @since 2025/2/7 16:06
 */
@JsonDeserialize(using = UserWorkJsonDeserializer::class)
class UserWork {
    var total: Int? = null
    var illusts: List<IllustThumbnail> = listOf()
    var novels: List<NovelThumbnail> = listOf()
    var manga: List<IllustThumbnail> = listOf()
}