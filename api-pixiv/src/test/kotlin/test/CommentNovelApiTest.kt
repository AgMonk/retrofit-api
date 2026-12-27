package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.CommentType
import kot.gin.retrofit.pixiv.response.setting.StampItem
import org.junit.jupiter.api.Test


/**
 * @author Gin
 * @since 2025/2/9 14:51
 */
class CommentNovelApiTest {
    private val factory = Common.factory()
    private val api = factory.commentNovelApi
    private val id = 23144305

    @Test
    fun roots() {
        api.roots(id).printBody()
    }

    @Test
    fun replies() {
        api.replies(50060631, 1).printBody()
    }

    @Test
    fun publishTest() {
        api.publish(
            type = CommentType.STAMP,
            id = id,
            stamp = StampItem(103)
        ).printBody()
    }

    @Test
    fun deleteTest() {
        api.delete(id, 51822209).printBody()
    }
}