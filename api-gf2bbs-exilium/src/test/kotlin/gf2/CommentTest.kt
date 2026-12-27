package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.comment.CommentFloorForm
import kot.gin.retrofit.parameter.comment.CommentListForm
import kot.gin.retrofit.parameter.comment.UserCommentForm
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/4/11 22:43
 */
class CommentTest : TestBase() {
    val api = repo.commentApi

    @Test
    fun list() {
        api.list(CommentListForm(topicId = 123389)).printBody()
//        api.list(CommentListForm(topicId = 123441)).printBody()
//        api.list(CommentListForm(topicId = 123526, onlyAuthor = true)).printBody()
    }

    @Test
    fun floorInfo() {
        api.floorInfo(CommentFloorForm(topicId = 123526, 123862)).printBody()
    }

    @Test
    fun detail() {
        api.detail(CommentFloorForm(topicId = 123526, 123862)).printBody()
    }

    @Test
    fun badLike() {
        api.bad(CommentFloorForm(topicId = 123526, 123862)).printBody()
        api.like(CommentFloorForm(topicId = 123526, 123862)).printBody()
    }

    @Test
    fun userComments() {
//        api.userComments(UserCommentForm(userId = 13763)).printBody()
        api.userComments(UserCommentForm(userId = 10545)).printBody()
    }
}