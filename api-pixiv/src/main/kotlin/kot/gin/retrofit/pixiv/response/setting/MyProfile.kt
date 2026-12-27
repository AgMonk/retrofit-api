package kot.gin.retrofit.pixiv.response.setting

import com.fasterxml.jackson.annotation.JsonAlias
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.pixiv.UnknownField
import kot.gin.retrofit.pixiv.asImageRequestBody
import kot.gin.retrofit.pixiv.response.enums.Restrict
import okhttp3.MultipartBody
import java.io.File

/**
 * 个人资料
 * @author BX-Gin
 * @since 2025/2/11 09:48
 * @property birthMonthAndDay 生日（月日）
 * @property birthYear 生日（年）
 * @property comment 自我介绍
 * @property coverImage 封面图地址(?)
 * @property externalService 其他服务
 * @property gender 性别
 * @property isOfficialUser 是否为官方用户
 * @property name 昵称
 * @property profileImage 头像地址
 * @property webpage 个人主页
 * @property pawoo [UnknownField]
 * @property location [UnknownField]
 * @property job [UnknownField]
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class MyProfile {
    var birthMonthAndDay: BirthMonthAndDay = BirthMonthAndDay()
    var birthYear: BirthYear = BirthYear()
    var comment: String = ""
    var externalService: ExternalService = ExternalService()
    var gender: Gender = Gender()
    @set:JsonAlias("isOfficialUser")
    var isOfficialUser: Boolean = false
    @set:JsonAlias("isPublisherUser")
    var isPublisherUser: UnknownField = null
    var name: String = ""
    var profileImage: String = ""
    var webpage: String = ""

    var coverImage: UnknownField = null
    var pawoo: UnknownField = null
    var location: UnknownField = null
    var job: UnknownField = null

    /**
     * 构造表单
     * @param cover 封面文件
     * @param avatar 头像文件
     * @return MultipartBody
     */
    fun buildForm(cover: File? = null, avatar: File? = null) = MultipartBody.Builder()
        .setType(MultipartBody.FORM)
        .addFormDataPart("profile", JacksonUtils.defaultMapper().writeValueAsString(this))
        .also {
            if (cover != null) it.addFormDataPart("cover_image", cover.name, cover.asImageRequestBody())
            if (avatar != null) it.addFormDataPart("profile_image", avatar.name, avatar.asImageRequestBody())
        }
        .build()

    companion object {

        class BirthMonthAndDay {
            var restriction = Restrict.PUBLIC
            var day: Int = 0
            var month: Int = 0
        }

        class BirthYear {
            var restriction = Restrict.PUBLIC
            var value: Int = 0
        }

        /**
         * 其他服务（其他社媒ID）
         * @property circlems String?
         * @property facebook String?
         * @property instagram String?
         * @property tumblr String?
         * @property twitter String?
         * @constructor
         */
        class ExternalService {
            var circlems: String? = null
            var facebook: String? = null
            var instagram: String? = null
            var tumblr: String? = null
            var twitter: String? = null
            var bluesky: UnknownField = null
        }

        class Gender {
            var restriction = Restrict.PUBLIC
            var value: Int = 0
        }
    }

}

