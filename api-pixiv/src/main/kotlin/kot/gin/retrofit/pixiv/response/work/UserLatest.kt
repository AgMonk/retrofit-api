package kot.gin.retrofit.pixiv.response.work

import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * @author BX-Gin
 * @since 2025/2/8 10:41
 */
class UserLatest {
    var illusts = linkedMapOf<Int, IllustThumbnail>()
    var novels = linkedMapOf<Int, NovelThumbnail>()
}