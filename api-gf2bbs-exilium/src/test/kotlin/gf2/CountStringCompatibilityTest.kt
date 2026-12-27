package gf2

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.response.comment.CommentInfo
import kot.gin.retrofit.response.search.TopicSearch
import kot.gin.retrofit.response.search.UserInfoSearch
import kot.gin.retrofit.response.topic.TopicDetail
import kot.gin.retrofit.response.topic.TopicInfo
import kot.gin.retrofit.response.user.UserDetail
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * 后端数量字段高值会返回“x.x万”文本，低值返回数字，模型需同时兼容两种响应。
 */
class CountStringCompatibilityTest {
    private val mapper = JacksonUtils.defaultMapper()
        .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)

    @Test
    fun topicDetailCountsAcceptTextAndNumber() {
        val detail = mapper.readValue(
            """
            {
              "topic_id": 228,
              "comment_num": "1.4万",
              "like_num": "1.2万",
              "view_num": "5.5万",
              "author_comment_num": "1.0万",
              "favor_num": "2.3万",
              "bad_num": "1.1万"
            }
            """.trimIndent(),
            TopicDetail::class.java
        )
        assertEquals("1.4万", detail.commentNum)
        assertEquals("1.2万", detail.likeNum)
        assertEquals("5.5万", detail.viewNum)
        assertEquals("1.0万", detail.authorCommentNum)
        assertEquals("2.3万", detail.favorNum)
        assertEquals("1.1万", detail.badNum)

        val numeric = mapper.readValue(
            """{"comment_num": 14230, "like_num": 11849, "author_comment_num": 26, "favor_num": 173, "bad_num": 10}""",
            TopicDetail::class.java
        )
        assertEquals("14230", numeric.commentNum)
        assertEquals("11849", numeric.likeNum)
        assertEquals("26", numeric.authorCommentNum)
        assertEquals("173", numeric.favorNum)
        assertEquals("10", numeric.badNum)
    }

    @Test
    fun topicListAndSearchCountsAcceptTextAndNumber() {
        val topic = mapper.readValue(
            """{"topic_id": 228, "comment_num": "1.4万", "like_num": "1.2万"}""",
            TopicInfo::class.java
        )
        assertEquals("1.4万", topic.commentNum)
        assertEquals("1.2万", topic.likeNum)

        val numericTopic = mapper.readValue(
            """{"topic_id": 228, "comment_num": 14230, "like_num": 11849}""",
            TopicInfo::class.java
        )
        assertEquals("14230", numericTopic.commentNum)
        assertEquals("11849", numericTopic.likeNum)

        val search = mapper.readValue(
            """{"topic_id": 228, "comment_num": "1.4万", "like_num": "1.2万"}""",
            TopicSearch::class.java
        )
        assertEquals("1.4万", search.commentNum)
        assertEquals("1.2万", search.likeNum)
    }

    @Test
    fun commentCountsAcceptTextAndNumber() {
        val comment = mapper.readValue(
            """{"comment_id": 1, "like_num": "1.2万", "dislike_num": "2.1万", "reply_num": "3.4万"}""",
            CommentInfo::class.java
        )
        assertEquals("1.2万", comment.likeNum)
        assertEquals("2.1万", comment.dislikeNum)
        assertEquals("3.4万", comment.replyNum)

        val numeric = mapper.readValue(
            """{"comment_id": 1, "like_num": 78, "dislike_num": 1, "reply_num": 112}""",
            CommentInfo::class.java
        )
        assertEquals("78", numeric.likeNum)
        assertEquals("1", numeric.dislikeNum)
        assertEquals("112", numeric.replyNum)
    }

    @Test
    fun userCountsAcceptTextAndNumber() {
        val user = mapper.readValue(
            """{"uid": 10006, "likes": "38.7万", "fans": "2.5万", "follows": "1.2万", "favors": "3.1万"}""",
            UserDetail::class.java
        )
        assertEquals("38.7万", user.likes)
        assertEquals("2.5万", user.fans)
        assertEquals("1.2万", user.follows)
        assertEquals("3.1万", user.favors)

        val numeric = mapper.readValue(
            """{"uid": 10006, "likes": 1452, "fans": 9904, "follows": 2, "favors": 0}""",
            UserDetail::class.java
        )
        assertEquals("9904", numeric.fans)
        assertEquals("2", numeric.follows)
        assertEquals("0", numeric.favors)

        val searchUser = mapper.readValue(
            """{"uid": 1, "fans_num": "1.1万"}""",
            UserInfoSearch::class.java
        )
        assertEquals("1.1万", searchUser.fansNum)
    }
}