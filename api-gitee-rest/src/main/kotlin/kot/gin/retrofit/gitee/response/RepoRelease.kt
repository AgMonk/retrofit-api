package kot.gin.retrofit.gitee.response

import com.fasterxml.jackson.annotation.JsonAlias
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * @author Gin
 * @since 2026/5/7 01:22
 */
class RepoRelease {
    var assets: List<Asset> = listOf()
    var body: String = ""

    @set:JsonAlias("created_at")
    var createdAt: ZonedDateTime = ZonedDateTime.now()
        set(value) {
            field = value.withZoneSameInstant(ZoneId.systemDefault())
        }
    var id: Int = 0
    var name: String = ""

    @set:JsonAlias("prerelease")
    var preRelease: Boolean = false

    @set:JsonAlias("tag_name")
    var tagName: String = ""


    class Asset {
        @set:JsonAlias("browser_download_url")
        var url = ""
        var name = ""
    }
}