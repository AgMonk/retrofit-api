package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.enums.MessageType
import kot.gin.retrofit.parameter.message.ReadForm
import org.junit.jupiter.api.Test

/**
 * @author Gin
 * @since 2026/4/11 02:50
 */
class MessageTest: TestBase() {
    val api = repo.messageApi
    @Test
    fun unreadNum() {
        api.unreadNum().printBody()
    }
    @Test
    fun list() {
        println("回复提醒")
        api.list(MessageType.COMMENT).printBody()
        println("获赞提醒")
        api.list(MessageType.LIKE, isPc = 1).printBody()
        println("关注提醒")
        api.list(MessageType.FOLLOW).printBody()
    }

    @Test
    fun read() {
        api.read(ReadForm(MessageType.NOTICE, 6531)).printBody()
    }

    @Test
    fun readAll() {
        api.readAll().printBody()
    }
}