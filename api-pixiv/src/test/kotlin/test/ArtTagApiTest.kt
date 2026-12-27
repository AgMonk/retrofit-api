package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.TagParam
import kot.gin.retrofit.pixiv.parameter.WorkType
import org.junit.jupiter.api.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 10:45
 */
class ArtTagApiTest {
    private val factory = Common.factory()
    private val api = factory.workTagApi
    private val pid = 99147997

    @Test
    fun tagsTest() {
        api.tags(WorkType.ILLUST, pid).printBody()
    }

    @Test
    fun suggestTest() {
        api.suggest("巨乳").printBody()
    }

    @Test
    fun infoTest() {
        api.info("ドールズフロントライン").printBody()
    }

    @Test
    fun addTest() {
        api.add(WorkType.ILLUST, pid, TagParam("巨乳")).printBody()
    }

    @Test
    fun deleteTest() {
        api.delete(WorkType.ILLUST, pid, TagParam("巨乳")).printBody()
    }
}