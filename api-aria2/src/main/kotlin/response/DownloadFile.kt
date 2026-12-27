package kot.gin.retrofit.aria2.response

/**
 * 下载文件信息
 * @author BX-Gin
 * @since 2025/2/19 17:00
 * @property completedLength 已完成的字节数
 * @property index 文件序号
 * @property length 文件大小
 * @property path 下载文件的绝对路径
 * @property selected String
 * @property uris List<DownloadFile.Uri>
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class DownloadFile {
    var completedLength = 0L
    var index = 0
    var length = 0L
    var path: String = ""
    var selected: String = ""
    var uris: List<Uri> = listOf()

    class Uri {
        var status: String = ""
        var uri: String =
            ""
    }
}