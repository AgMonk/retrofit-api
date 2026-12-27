package kot.gin.retrofit.pixiv.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 评论类型
 * @author BX-Gin
 * @from 2024/2/24 14:32
 */
enum class CommentType : PValue {
    /**
     * 文字评论
     */
    COMMENT,

    /**
     * 表情贴图
     */
    STAMP,

    ;

    override fun parameterValue() = name.lowercase()
}