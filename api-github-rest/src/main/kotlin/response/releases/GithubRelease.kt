package kot.gin.retrofit.github.response.releases

import kot.gin.retrofit.common.retrofit.callback.FileDownloadCallback
import kot.gin.retrofit.common.retrofit.service.FileDownloadService.Companion.downloadFile
import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * GithubRelease
 * @author Gin
 * @since 2025/2/15 01:25
 * @property
 */
@Suppress("SpellCheckingInspection", "MemberVisibilityCanBePrivate", "unused")
class GithubRelease {
    var assets: List<Asset> = listOf()
    var assetsUrl: String = ""
    var author: Author = Author()
    var body: String = ""
    var createdAt by Zdt()
    var draft: Boolean = false
    var htmlUrl: String = ""
    var id: Int = 0
    var name: String = ""
    var nodeId: String = ""
    var prerelease: Boolean = false
    var publishedAt by Zdt()
    var tagName: String = ""
    var tarballUrl: String = ""
    var targetCommitish: String = ""
    var uploadUrl: String = ""
    var url: String = ""
    var zipballUrl: String = ""

    class Asset {
        var browserDownloadUrl: String = ""
        var contentType: String = ""
        var createdAt by Zdt()
        var downloadCount: Int = 0
        var id: Int = 0
        var label: String = ""
        var name: String = ""
        var nodeId: String = ""
        var size: Int = 0
        var state: String = ""
        var updatedAt by Zdt()
        var uploader: Uploader = Uploader()
        var url: String = ""

        /**
         * 下载该附件
         * @param prefix url前缀，可以添加代理域名，需以 / 结尾，如 https://ghfast.top/
         * @param callback FileDownloadCallback
         * @return Unit
         */
        fun download(callback: FileDownloadCallback, prefix: String = "") = prefix.plus(browserDownloadUrl).downloadFile(callback)
    }


    companion object {

        class Author {
            var avatarUrl: String = ""
            var eventsUrl: String = ""
            var followersUrl: String = ""
            var followingUrl: String = ""
            var gistsUrl: String = ""
            var gravatarId: String = ""
            var htmlUrl: String = ""
            var id: Int = 0
            var login: String = ""
            var nodeId: String = ""
            var organizationsUrl: String = ""
            var receivedEventsUrl: String = ""
            var reposUrl: String = ""
            var siteAdmin: Boolean = false
            var starredUrl: String = ""
            var subscriptionsUrl: String = ""
            var type: String = ""
            var url: String = ""
            var userViewType: String = ""
        }

        class Uploader {
            var avatarUrl: String = ""
            var eventsUrl: String = ""
            var followersUrl: String = ""
            var followingUrl: String = ""
            var gistsUrl: String = ""
            var gravatarId: String = ""
            var htmlUrl: String = ""
            var id: Int = 0
            var login: String = ""
            var nodeId: String = ""
            var organizationsUrl: String = ""
            var receivedEventsUrl: String = ""
            var reposUrl: String = ""
            var siteAdmin: Boolean = false
            var starredUrl: String = ""
            var subscriptionsUrl: String = ""
            var type: String = ""
            var url: String = ""
            var userViewType: String = ""
        }
    }
}
