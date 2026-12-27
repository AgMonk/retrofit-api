package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.WorkType
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/6 17:29
 */
class FollowDiscoveryApiTest {
    private val factory = Common.factory()
    private val api = factory.followDiscoveryApi


    @Test
    fun discoverIllustsTest() {
        api.discoverIllusts().printBody()
    }

    @Test
    fun discoverNovelsTest() {
        api.discoverNovels().printBody()
    }

    @Test
    fun latestIllustTest() {
        api.latest(WorkType.ILLUST).printBody()
    }
    @Test
    fun latestNovelTest() {
        api.latest(WorkType.NOVEL).printBody()
    }


}