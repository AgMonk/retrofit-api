package kot.gin.retrofit.iwara.response.video

import kot.gin.retrofit.common.retrofit.UnknownField
import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.iwara.api.VideoApi
import kot.gin.retrofit.iwara.enums.Rating
import kot.gin.retrofit.iwara.response.file.IwaraFile
import kot.gin.retrofit.iwara.response.tag.IwaraTag
import kot.gin.retrofit.iwara.response.user.IwaraUser
import java.net.URL
import java.security.MessageDigest

/**
 * Iwara视频
 * @author BX-Gin
 * @since 2025/2/18 14:06
 * @property file 文件信息,当视频来自外部网站时为空
 * @property id 视频ID
 * @property liked 是否已喜欢
 * @property numComments 评论数
 * @property numLikes 喜欢数
 * @property numViews 播放数
 * @property private 是否为私有视频
 * @property rating 内容分级
 * @property status String
 * @property tags List<IwaraTag>
 * @property thumbnail 显示的缩略图序号, 列表为: [IwaraFile.thumbnailUrls]
 * @property title 标题
 * @property unlisted Boolean
 * @property createdAt ZonedDateTime?
 * @property updatedAt ZonedDateTime?
 * @property user [IwaraUser]
 * @property slug 另一种格式的标题
 * @property body 视频介绍
 * @property customThumbnail UnknownField
 * @property embedUrl 嵌入URL，当视频来自外部网站时，为外部URL
 * @property fileUrl 获取视频下载地址的请求URL, [VideoApi.detail] 请求时包含
 * @property xVersion 获取下载地址的请求头 X-Version
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class IwaraVideo {
    var file: IwaraFile? = null
    var id = ""
    var liked = false
    var numComments = 0
    var numLikes = 0
    var numViews = 0
    var private = false
    var rating: Rating? = null
    var slug: String? = null
    var status = ""
    var tags: List<IwaraTag> = listOf()
    var thumbnail = 0
    var title = ""
    var unlisted = false
    var createdAt by Zdt()
    var updatedAt by Zdt()
    var user: IwaraUser = IwaraUser()

    var body: String? = null
    var customThumbnail: UnknownField = null
    var embedUrl: String? = null

    var fileUrl: String? = null

    val xVersion
        get() = fileUrl?.let { getXVersion(it) }

    companion object {
        /**
         * 计算方法在.js文件中搜索： "X-Version"
         */
        fun getXVersion(urlString: String): String {
            val url = URL(urlString)
            val pathLastSegment = url.path.split("/").last()
            val expires = url.query?.split("&")?.find { it.startsWith("expires=") }?.split("=")?.get(1)
            val input = listOf(pathLastSegment, expires, "mSvL05GfEmeEmsEYfGCnVpEjYgTJraJN").joinToString("_")
            val data = input.toByteArray(Charsets.UTF_8)

            val digest = MessageDigest.getInstance("SHA-1")
            val hashBytes = digest.digest(data)

            return hashBytes.joinToString("") { "%02x".format(it) }
        }
    }
}