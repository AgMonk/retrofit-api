package test

import Common
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.pixiv.parameter.WorkType
import org.junit.jupiter.api.Test

/**
 * @author BX-Gin
 * @since 2025/2/7 17:25
 */
class SeriesApiTest {
    private val factory = Common.factory()
    private val api = factory.seriesApi
    private val novelSeriesId = 13220414
    private val mangaSeriesId = 60201

    @Test
    fun novelTest() {
        api.novel(novelSeriesId).printBody()
    }

    @Test
    fun titlesTest() {
        api.titles(novelSeriesId).printBody()
    }

    @Test
    fun contentTest() {
        api.content(novelSeriesId).printBody()
    }

    @Test
    fun watchTest() {
        api.watch(WorkType.NOVEL, novelSeriesId).printBody()
    }

    @Test
    fun unwatchTest() {
        api.unwatch(WorkType.NOVEL, novelSeriesId).printBody()
    }

    @Test
    fun illustTest() {
        api.illust(mangaSeriesId).printBody()
    }

    @Test
    fun mangaWatchTest() {
        api.watch(WorkType.ILLUST, mangaSeriesId).printBody()
    }

    @Test
    fun mangaUnwatchTest() {
        api.unwatch(WorkType.ILLUST, mangaSeriesId).printBody()
    }

    @Test
    fun watchListManga() {
        api.watchListManga().printBody()
    }

    @Test
    fun watchListNovel() {
        api.watchListNovel().printBody()
    }

    @Test
    fun notificationOn() {
        api.notificationOn(WorkType.NOVEL, novelSeriesId).printBody()
    }

    @Test
    fun notificationOff() {
        api.notificationOff(WorkType.NOVEL, novelSeriesId).printBody()
    }
}