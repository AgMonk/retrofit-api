package ex

import exRepository
import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.exhentai.enums.GalleryMode
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryPage
import java.io.File
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/12 15:29
 */
class ExPagerApiTest {
    private val repository = exRepository()
    private val api = repository.exPagerApi
    private val tempDir = File("./temp_html")

    @Test
    fun main_minimal() {
        main(GalleryMode.Minimal).printJson()
    }

    @Test
    fun main_minimal_plus() {
        main(GalleryMode.MinimalPlus).printJson()
    }

    @Test
    fun main_compact() {
        main(GalleryMode.Compact).printJson()
    }

    @Test
    fun main_extended() {
        main(GalleryMode.Extended).printJson()
    }

    @Test
    fun main_thumbnail() {
        main(GalleryMode.Thumbnail).printJson()
    }

    @Test
    fun watched_minimal() {
        watched(GalleryMode.Minimal).printJson()
    }

    @Test
    fun watched_minimal_plus() {
        watched(GalleryMode.MinimalPlus).printJson()
    }

    @Test
    fun watched_compact() {
        watched(GalleryMode.Compact).printJson()
    }

    @Test
    fun watched_extended() {
        watched(GalleryMode.Extended).printJson()
    }

    @Test
    fun watched_thumbnail() {
        watched(GalleryMode.Thumbnail).printJson()
    }

    @Test
    fun favoritesTest() {
        api.favorites().printBody()
    }

    @Test
    fun favorUpdateTest() {
        api.favoritesUpdate(
            favFolderIndex = 8,
            action = "delete",
            gidList = listOf(2457992, 2245971)
        ).printBody()
    }

    private fun main(mode: GalleryMode, force: Boolean = false): ExGalleryPage? {
        val file = File(tempDir, "/main/$mode.html")
        file.parentFile.mkdirs()
        if (file.exists() && !force) {
            return ExGalleryPage(file)
        }
        val exGalleryPage = api.main(mode = mode).execute().body()
        file.writeText(exGalleryPage?.document.toString())
        return exGalleryPage
    }

    private fun watched(mode: GalleryMode, force: Boolean = false): ExGalleryPage? {
        val file = File(tempDir, "/watched/$mode.html")
        file.parentFile.mkdirs()
        if (file.exists() && !force) {
            return ExGalleryPage(file)
        }
        val exGalleryPage = api.watched(mode = mode).execute().body()
        file.writeText(exGalleryPage?.document.toString())
        return exGalleryPage
    }


}