package kot.gin.retrofit.parameter.message

import kot.gin.retrofit.enums.MessageType

/**
 * 读消息表单
 * @param type 消息类型
 * @param msgId 消息id
 * @author Gin
 * @since 2026/4/11 16:54
 */

data class ReadForm(
    val type: MessageType,
    val msgId: Int,
)