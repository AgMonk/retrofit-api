package kot.gin.retrofit.parameter.config

/**
 * 用户修改表单
 * @param avatar 头像地址，来自: [kot.gin.retrofit.response.config.AvatarInfo.imgAddr]
 * @param avatarFrame 头像框ID，来自 [kot.gin.retrofit.response.config.AvatarFrame.id]；0 表示不带头像框
 * @param nickName 昵称
 * @param signature 签名
 */
data class UserModifyForm(
    val avatar: String,
    val avatarFrame: Int,
    val nickName: String,
    val signature: String
)