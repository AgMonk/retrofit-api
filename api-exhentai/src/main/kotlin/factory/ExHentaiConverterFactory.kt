package kot.gin.retrofit.exhentai.factory

import kot.gin.retrofit.exhentai.response.gallery.ExGalleryDetail
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryFavPage
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryFavorite
import kot.gin.retrofit.exhentai.response.gallery.ExGalleryPage
import kot.gin.retrofit.exhentai.response.image.ExImagePreview
import kot.gin.retrofit.exhentai.response.torrent.ExGalleryTorrentData
import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import java.lang.reflect.Type

/**
 * @author BX-Gin
 * @since 2025/2/12 15:12
 */
class ExHentaiConverterFactory : Converter.Factory() {
    override fun responseBodyConverter(type: Type, annotations: Array<out Annotation>, retrofit: Retrofit): Converter<ResponseBody, *>? {
        return when (type) {
            ExGalleryDetail::class.java -> ExGalleryDetail.Converter
            ExGalleryPage::class.java -> ExGalleryPage.Converter
            ExGalleryFavPage::class.java -> ExGalleryFavPage.Converter
            ExImagePreview::class.java -> ExImagePreview.Converter
            ExGalleryFavorite::class.java -> ExGalleryFavorite.Converter
            ExGalleryTorrentData::class.java -> ExGalleryTorrentData.Converter
            else -> return super.responseBodyConverter(type, annotations, retrofit)
        }
    }
}