package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.FullWorkType
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 15:44
 */
class UserWorkApiTest {
    private val factory = Common.factory()
    private val api = factory.userWorkApi
    private val userId = 16679661

    @Test
    fun topTest() {
        api.top(userId).printBody()
    }

    @Test
    fun allTest() {
        api.all(userId).printBody()
    }

    @Test
    fun illustsTest() {
        api.illusts(
            userId, setOf(
                126570777,
                126314418,
                126095231,
            )
        ).printBody()
    }

    @Test
    fun novelsTest() {
        api.novels(
            userId, setOf(
                21698169,
                21896632,
                22200010,
            )
        ).printBody()
    }

    @Test
    fun tagsTest() {
        api.tags(userId, FullWorkType.NOVELS).printBody()
    }

    @Test
    fun tagWorksNovelTest() {
        api.tagWorks(userId, FullWorkType.NOVELS, "少女前线").printBody()
    }

    @Test
    fun tagWorksIllustTest() {
        api.tagWorks(userId, FullWorkType.ILLUSTS, "変身").printBody()
    }

    @Test
    fun latestTest() {
        api.latest(userId).printBody()
    }
}