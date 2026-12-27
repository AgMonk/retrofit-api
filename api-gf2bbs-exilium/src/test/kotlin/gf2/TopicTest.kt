package gf2

import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.enums.TopicSortType
import kot.gin.retrofit.parameter.topic.TopicLikesForm
import kot.gin.retrofit.parameter.vote.VoteForm
import org.junit.jupiter.api.Test

/**
 * @author Gin
 * @since 2026/4/11 22:43
 */
class TopicTest : TestBase() {
    val api = repo.topicApi

    @Test
    fun top() {
        api.top(1).printBody()
    }

    @Test
    fun listByFollow() {
        val res1 = api.listByFollow().execute().body()?.data ?: return

        res1.printJson("res1")

        val res2 = api.listByFollow(
            lastTid = res1.lastTid,
            pubTime = res1.pubTime
        ).execute().body()?.data ?: return

        res2.printJson("res2")
    }

    @Test
    fun listByCategory() {
        val res1 = api.listByCategory(
            categoryId = 1,
            sortType = TopicSortType.CREATED_DESC
        ).execute().body()?.data ?: return

        res1.printJson("res1")

        val res2 = api.listByCategory(
            categoryId = 1,
            sortType = TopicSortType.CREATED_DESC,
            lastTid = res1.lastTid,
            pubTime = res1.pubTime,
        ).execute().body()?.data ?: return

        res2.printJson("res2")
    }

    @Test
    fun listUserFavor() {
        api.listUserFavor().printBody()
        api.listUserFavor(26717).printBody()
    }

    @Test
    fun listByUser() {
        val res1 = api.listByUser(userId = 10545).execute().body()?.data ?: return

        res1.printJson("res1")

        val res2 = api.listByUser(
            userId = 10545,
            lastTid = res1.lastTid,
            pubTime = res1.pubTime
        ).execute().body()?.data ?: return

        res2.printJson("res2")
    }

    @Test
    fun listByTheme() {
        val res1 = api.listByTheme(120).execute().body()?.data ?: return
        res1.printJson("res1")
        val res2 = api.listByTheme(
            120,
            hotValue = res1.hotValue,
            replyTime = res1.replyTime
        ).execute().body()?.data ?: return
        res2.printJson("res2")
    }

    @Test
    fun detail() {
//        api.detail(16354).printBody()
//        api.detail(123389).printBody()
//        api.detail(128518).printBody()
        api.detail(128138).printBody()
    }

    @Test
    fun share() {
        api.share(16354).printBody()
    }

    @Test
    fun badLike() {
        api.bad(38796).printBody()
        api.like(38796).printBody()
    }

    @Test
    fun favor() {
        api.favor(38796).printBody()
        api.favor(38796).printBody()
    }

    @Test
    fun voteSubmit() {
        api.voteSubmit(VoteForm(128518, 4,listOf(16))).printBody()
    }

    @Test
    fun likes() {
        api.likes(TopicLikesForm(38796)).printBody()
    }

}