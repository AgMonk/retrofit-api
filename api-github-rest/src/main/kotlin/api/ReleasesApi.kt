package kot.gin.retrofit.github.api

import kot.gin.retrofit.github.response.releases.GithubRelease
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * @author Gin
 * @since 2025/2/15 01:09
 */
interface ReleasesApi {
    /**
     * 查询 Releases
     * - [官方文档](https://docs.github.com/en/rest/releases/releases?apiVersion=2022-11-28#list-releases)
     */
    @GET("repos/{OWNER}/{REPO}/releases")
    fun list(
        @Path("OWNER") owner: String,
        @Path("REPO") repo: String,
        @Query("page") page: Int = 1,
        @Query("per_page") size: Int = 30,
    ): Call<List<GithubRelease>>

    @GET("repos/{OWNER}/{REPO}/releases/latest")
    fun latest(@Path("OWNER") owner: String, @Path("REPO") repo: String): Call<GithubRelease>
}