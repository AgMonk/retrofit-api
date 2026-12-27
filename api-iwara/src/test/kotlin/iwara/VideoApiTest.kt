package iwara

import BaseTest
import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.iwara.parameter.CommentForm
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/18 15:46
 */
class VideoApiTest : BaseTest() {
    private val videoId = "5MRYBvtqx3pTnn"
    private val api = repository.videoApi
    private val commentApi = repository.commentApi

    @Test
    fun pageTest() {
        api.page().printBody()
    }

    @Test
    fun detailTest() {
        val body = api.detail(videoId).execute().body()
        body.printJson()

        body?.fileUrl?.let {
            println("=".repeat(30) + " files " + "=".repeat(30))
            api.files(it, body.xVersion).printBody()
        }
    }

    @Test
    fun relatedTest() {
        api.related(videoId, limit = 10).printBody()
    }

    @Test
    fun likesTest() {
        api.likes(videoId).printBody()
    }

    @Test
    fun commentsTest() {
        val videoId = "RwegwWaxR93kzj"
        api.comments(videoId).execute().body()?.let { pageData ->
            pageData.printJson()
            pageData.results.firstOrNull { it.numReplies > 0 }?.id?.let {
                api.comments(videoId, parent = it).printBody()
            }
        }
    }

    @Test
    fun commentsPostTest() {
        api.commentsPost(videoId, CommentForm("焯你奶奶(滑稽)")).execute().body()?.let { comment ->
            comment.printJson()

            commentApi.update(comment.id, CommentForm("我是你奶奶(滑稽)")).printBody()

            commentApi.delete(comment.id).execute()
        }
    }

    @Test
    fun searchTest() {
        api.search("416").printBody()
    }

}