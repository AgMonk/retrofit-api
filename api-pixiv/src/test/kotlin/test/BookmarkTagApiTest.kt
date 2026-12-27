package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.WorkTypes
import kot.gin.retrofit.pixiv.parameter.bookmark.AddBookmarkTagsParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RenameTagEstimateParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RenameTagParam
import kotlin.test.Test

/**
 * 收藏标签相关API测试
 * @author BX-Gin
 * @since 2025/2/6 12:34
 */
class BookmarkTagApiTest {
    private val factory = Common.factory()
    private val api = factory.bookmarkTagApi

    @Test
    fun tagsTest() {
        api.tags(WorkTypes.ILLUSTS, 57680761).printBody()
    }

    @Test
    fun illustTest() {
        api.illust(120926735).printBody()
    }

    @Test
    fun novelTest() {
        api.novel(24534891).printBody()
    }

    @Test
    fun renameEstimateTest() {
        api.renameEstimate(WorkTypes.ILLUSTS, RenameTagEstimateParam("神里綾華")).printBody()
    }

    @Test
    fun renameProgressTest() {
        api.renameProgress(WorkTypes.ILLUSTS).printBody()
    }

    @Test
    fun addTagsTest() {
        api.addTags(WorkTypes.ILLUSTS, AddBookmarkTagsParam(setOf(29424952297), setOf("飞鸟马时(兔女郎)"))).printBody()
        api.illust(126935999).printBody()
    }


    @Test
    fun renameTest() {
        renameEstimateTest()
        api.rename(WorkTypes.ILLUSTS, RenameTagParam("神里綾華", "神里绫华(原神)")).printBody()
        renameProgressTest()
    }


}