package kot.gin.retrofit.pixiv.response.profile

import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail

/**
 * 用户作品概况的公共字段
 * @author BX-Gin
 * @since 2025/2/12 10:17
 * @property illusts 快照： 插图/动图
 * @property novels 快照： 小说
 * @property manga 快照： 漫画
 * @constructor
 */
open class ProfileBase {
    var illusts = linkedMapOf<Int, IllustThumbnail>()
    var novels = linkedMapOf<Int, IllustThumbnail>()
    var manga = linkedMapOf<Int, IllustThumbnail>()
}