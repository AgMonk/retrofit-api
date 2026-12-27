package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.enums.FeedbackType
import kot.gin.retrofit.parameter.user.BlockUserForm
import kot.gin.retrofit.parameter.user.FeedbackForm
import kot.gin.retrofit.parameter.user.UserDetailForm
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/4/11 22:43
 */
class UserTest : TestBase() {
    val api = repo.userApi

    @Test
    fun info() {
//        api.detail().printBody()
//        api.detail(UserDetailForm(10544)).printBody()
        api.detail(UserDetailForm(30411)).printBody()
    }

    @Test
    fun follow() {
        api.follow(13763).printBody()
        api.follow(13763).printBody()
    }

    @Test
    fun follows() {
        api.follows(15449).printBody()
        api.follows(15449, 2).printBody()
    }
    @Test
    fun fans() {
        api.fans().printBody()
        api.fans(uid = 2).printBody()
    }

    @Test
    fun recommend() {
        api.recommend().printBody()
    }

    @Test
    fun block() {
        api.block(BlockUserForm(15449)).printBody()
        api.block(BlockUserForm(15449)).printBody()
    }

    @Test
    fun black() {
        api.black(UserDetailForm(15449)).printBody()
        api.black(UserDetailForm(15449)).printBody()
    }

    /**
     * 会真实提交反馈, 按需手动执行
     */
//    @Test
    fun feedback() {
        api.feedback(FeedbackForm(type = FeedbackType.FUNCTION_EXCEPTION, content = "自动化测试反馈内容, 请忽略", contactInfo = "test")).printBody()
    }
}
