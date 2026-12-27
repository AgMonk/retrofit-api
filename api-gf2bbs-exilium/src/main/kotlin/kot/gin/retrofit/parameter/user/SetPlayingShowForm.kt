package kot.gin.retrofit.parameter.user

/**
 * 设置个人主页战绩展示项
 * @property showType 展示类型：0 不展示，1 扩编实练，2 深境回响，3 迭代回廊
 */
data class SetPlayingShowForm(
    val showType: Int,
)