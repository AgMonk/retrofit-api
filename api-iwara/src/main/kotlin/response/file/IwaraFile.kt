package kot.gin.retrofit.iwara.response.file

import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * @author BX-Gin
 * @since 2025/2/18 14:07
 * @property animatedPreview 是否有动画预览
 * @property duration 视频长度(秒)
 * @property numThumbnails 缩略图数量
 * @property height 图片高
 * @property width 图片宽
 * @property id String
 * @property mime String
 * @property name String
 * @property path String
 * @property size Int
 * @property type String
 * @property createdAt ZonedDateTime?
 * @property updatedAt ZonedDateTime?
 * @property animatedPreviewUrl 动画预览图地址
 * @property thumbnailUrls 缩略图地址列表(小)
 * @property originalUrls 缩略图地址列表(大)
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class IwaraFile {
    var animatedPreview: Boolean = false
    var duration: Int? = null
    var height: Int? = null
    var id: String = ""
    var mime: String = ""
    var name: String = ""
    var numThumbnails = 0
    var path: String = ""
    var size: Int = 0
    var type: String = ""
    var width: Int? = null

    var createdAt by Zdt()
    var updatedAt by Zdt()

    val animatedPreviewUrl
        get() = if (animatedPreview) "https://i.iwara.tv/image/original/${id}/preview.webp" else null

    val thumbnailUrls: List<String>
        get() {
            val list = mutableListOf<String>()
            repeat(numThumbnails) {
                list.add("https://i.iwara.tv/image/thumbnail/${id}/thumbnail-${it.toString().padStart(2, '0')}.jpg")
            }
            return list
        }

    val originalUrls: List<String>
        get() {
            val list = mutableListOf<String>()
            repeat(numThumbnails) {
                list.add("https://i.iwara.tv/image/original/${id}/thumbnail-${it.toString().padStart(2, '0')}.jpg")
            }
            return list
        }
}