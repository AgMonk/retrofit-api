package kot.gin.retrofit.iwara.response.comment

import kot.gin.retrofit.common.retrofit.utils.Zdt
import kot.gin.retrofit.iwara.response.user.IwaraUser

/**
 * 评论
 * @author BX-Gin
 * @since 2025/2/19 09:57
 * @property approved Boolean
 * @property body 正文
 * @property createdAt String
 * @property id String
 * @property numReplies 楼中楼评论数
 * @property parent 当前评论的父评论（如果本评论是楼中楼评论）
 * @property createdAt
 * @property updatedAt
 * @property user IwaraUser
 * @property videoId String
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class IwaraComment {
    var approved: Boolean = false
    var body: String = ""
    var id: String = ""
    var numReplies: Int = 0
    var parent: IwaraComment? = null
    var user: IwaraUser? = null
    var videoId: String = ""

    var createdAt by Zdt()
    var updatedAt by Zdt()
}