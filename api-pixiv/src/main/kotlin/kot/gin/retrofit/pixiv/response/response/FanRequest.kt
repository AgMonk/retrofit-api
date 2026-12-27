package kot.gin.retrofit.pixiv.response.response

import kot.gin.retrofit.pixiv.UnknownField

/**
 * 粉丝约稿
 * @author bx002
 * @since 2024/2/18 15:23
 */
class FanRequest {
    var request: RequestInfo? = null

    /**
     * 创作者
     */
    var creator = UserInfo()

    /**
     * 约稿方(粉丝)
     */
    var fan: UserInfo? = null

    var editable: Boolean? = false

    var collaborateStatus: UnknownField = null

    companion object {
        class UserInfo {
            /**
             * 头像链接
             */
            var profileImg = ""

            /**
             * 用户id
             */
            var userId = 0

            /**
             * 用户昵称
             */
            var userName = ""
        }

        /**
         * 约稿要求
         */
        class RequestInfo {
            var requestId = 0
            var requestTags = listOf<String>()
            var requestStatus = ""
            var role = ""
            var requestProposal: UnknownField = null
            var requestPrice: UnknownField = null
            var plan: UnknownField = null
            var postWork: UnknownField = null
            var requestAdultFlg: UnknownField = null
        }
    }
}