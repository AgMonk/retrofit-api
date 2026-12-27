package kot.gin.retrofit.github.api

import kot.gin.retrofit.common.retrofit.utils.StreamProgress
import kot.gin.retrofit.common.retrofit.utils.StreamProgress.Companion.copyToWithProgress
import kot.gin.retrofit.github.repository.GithubAssetRepository
import kot.gin.retrofit.github.repository.GithubAssetRepository.Companion.PROXY_HOST
import kot.gin.retrofit.github.response.releases.GithubRelease
import kot.gin.retrofit.github.utils.FileUtils.Companion.gunzip
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Streaming
import java.io.File

/**
 * @author Gin
 * @since 2025/2/16 01:18
 */
interface AssetApi {
    /**
     * 下载 [GithubRelease.Asset]
     * @param owner 仓库所有者
     * @param repo 仓库名
     * @param tagName 标签名: [GithubRelease.tagName]
     * @param filename 文件名: [GithubRelease.Asset.name]
     */
    @GET("{OWNER}/{REPO}/releases/download/{tagName}/{filename}")
    @Streaming
    fun download(
        @Path("OWNER") owner: String,
        @Path("REPO") repo: String,
        @Path("tagName") tagName: String,
        @Path("filename") filename: String,
    ): Call<ResponseBody>


    companion object {
        fun sample(onProgress: (StreamProgress) -> Unit): File {
            val filename = "db.full.json.gz"
            val file = File(System.getProperty("java.io.tmpdir"), filename)
            if (file.exists()) file.delete()
            file.parentFile?.mkdirs()

            GithubAssetRepository(PROXY_HOST).assetApi.download(
                owner = "EhTagTranslation",
                repo = "Database",
                tagName = "v6.12139.1",
                filename = filename
            ).execute().body()?.apply {
                byteStream().copyToWithProgress(contentLength(), file.outputStream(), onProgress = onProgress)
            }

            val jsonFile = file.gunzip()
            file.delete()
            return jsonFile
        }
    }
}