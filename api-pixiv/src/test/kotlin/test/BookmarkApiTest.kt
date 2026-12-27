package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.WorkType
import kot.gin.retrofit.pixiv.parameter.WorkTypes
import kot.gin.retrofit.pixiv.parameter.bookmark.AddBookmarkParam
import kot.gin.retrofit.pixiv.parameter.bookmark.BookmarkRestrict
import kot.gin.retrofit.pixiv.parameter.bookmark.RemoveBookmarkParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RestrictBookmarkParam
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/6 15:54
 */
class BookmarkApiTest {
    private val factory = Common.factory()
    private val api = factory.bookmarkApi


    @Test
    fun illustsTest() {
        api.illusts(57680761).printBody()
        // api.illusts(57680761, tag = "未分類").printBody()
    }

    @Test
    fun novelsTest() {
        api.novels(57680761).printBody()
    }

    @Test
    fun dataTest() {
        api.data(WorkType.ILLUST, 126902609).printBody()
        api.data(WorkType.NOVEL, 14505219).printBody()
    }

    @Test
    fun restrictTest() {
        api.restrict(WorkTypes.NOVELS, RestrictBookmarkParam(setOf(2611395922), BookmarkRestrict.PUBLIC)).printBody()
    }

    @Test
    fun addIllustTest() {
        api.addIllust(AddBookmarkParam.Illust(126935999)).printBody()
    }

    @Test
    fun addNovelTest() {
        api.addNovel(AddBookmarkParam.Novel(14505219)).printBody()
    }

    @Test
    fun removeTest() {
        // api.remove(ArtType.ILLUSTS, RemoveBookmarkParam(setOf(29434456580))).printBody()
        api.remove(WorkTypes.NOVELS, RemoveBookmarkParam(setOf(3014354005))).printBody()
    }
}