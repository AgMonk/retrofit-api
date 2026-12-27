package ex

import exRepository
import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryDetail
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryFavorite
import kot.gin.retrofit.exhentai.response.image.ExImagePreview
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import java.io.File

/**
 * @author BX-Gin
 * @since 2025/2/13 17:15
 */
class ExGalleryApiTest {
    private val repository = exRepository()
    private val api = repository.exGalleryApi
    private val tempDir = File("./temp_html")

    @Test
    fun detail() {
        val force = false
        // detail(3228722, "01a2dbed0b", force)?.printJson()
        // println("=".repeat(90))
        // detail(3236757, "fdff3e63d3", force)?.printJson()
        // println("=".repeat(90))
        // detail(3231120, "b0a0d43157", force)?.printJson()
        // println("=".repeat(90))
        // detail(3229359, "413788db6d", force)?.printJson()
        println("=".repeat(90))
        detail(3216620, "db5cbaa3fc", force)?.printJson()
        // println("=".repeat(90))
        // detail(2109311, "640e542c36", force)?.printJson()
    }

    @Test
    @Tag("torrents")
    fun torrentsTest1() {
        api.torrents(3249459, "dd011a9829").printBody()
    }

    @Test
    @Tag("torrents")
    fun torrentsTest2() {
        api.torrents(3251096, "78f4270993").printBody()
    }

    @Test
    fun previewTest() {
        val force = true
        preview("823620cfec", "3229359-1", force).printJson()
    }

    @Test
    fun favoriteTest() {
        val force = false
        favorite(3228722, "01a2dbed0b", force)?.printJson()
    }

    @Test
    fun favorUpdateTest() {
        api.favorUpdate(3228722, "01a2dbed0b", 1).execute()
    }

    @Test
    fun favorDeleteTest() {
        api.favorDelete(3228722, "01a2dbed0b").execute()
    }

    private fun favorite(gid: Int, token: String, force: Boolean = false): ExGalleryFavorite? {
        val file = File(tempDir, "/favor/${gid}_$token.html")
        if (file.exists() && !force) {
            println("[DEBUG] 读取缓存: $file")
            return ExGalleryFavorite(file.readText())
        }
        file.parentFile.mkdirs()
        val favorite = api.favorite(gid, token).execute().body()
        file.writeText(favorite?.document.toString())
        return favorite
    }


    private fun preview(token: String, id: String, force: Boolean = false): ExImagePreview? {
        val file = File(tempDir, "/preview/${token}_$id.html")
        if (file.exists() && !force) {
            println("[DEBUG] 读取缓存: $file")
            return ExImagePreview(file.readText())
        }
        file.parentFile.mkdirs()
        val imagePreview = api.preview(token, id).execute().body()
        file.writeText(imagePreview?.document.toString())
        return imagePreview
    }

    private fun detail(gid: Int, token: String, force: Boolean = false): ExGalleryDetail? {
        val file = File(tempDir, "/gallery/${gid}_$token.html")
        if (file.exists() && !force) {
            return ExGalleryDetail(file.readText())
        }
        file.parentFile.mkdirs()
        val galleryDetail = api.detail(gid, token).execute().body()
        file.writeText(galleryDetail?.document.toString())
        return galleryDetail
    }
}