package kot.gin.retrofit.aria2.response

import kot.gin.retrofit.aria2.enums.Aria2TaskStatus
import kot.gin.retrofit.common.retrofit.UnknownField
import java.io.File

/**
 * 下载任务
 * - 仅包含部分字段，[完整字段](https://aria2.github.io/manual/en/html/aria2c.html#aria2.tellStatus)
 * @author BX-Gin
 * @since 2025/2/19 16:59
 * @property bitfield 下载进度的十六进制表示法，每一位代表一个分段
 * @property completedLength 已完成字节数
 * @property connections 线程数
 * @property dir 下载目录
 * @property downloadSpeed 下载速度
 * @property errorCode 错误代码, 含义见: [ExitStatus](https://aria2.github.io/manual/en/html/aria2c.html#exit-status)
 * @property errorMessage 错误信息
 * @property files 文件列表
 * @property gid 任务id
 * @property numPieces 分段数，也即 [bitfield] 的长度
 * @property pieceLength 分段长度
 * @property status 状态
 * @property totalLength 总字节数
 * @property uploadLength 上传字节数
 * @property uploadSpeed 上传速度
 * @property completed 是否已完成
 * @property percent 下载进度百分比
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class DownloadTask {
    var gid: String? = null
    var status: Aria2TaskStatus? = null
    var totalLength: Long? = null
    var completedLength: Long? = null
    var uploadLength: Long? = null
    var bitfield: String? = null
    var downloadSpeed: Int? = null
    var uploadSpeed: Int? = null
    var infoHash: UnknownField = null
    var numSeeders: UnknownField = null
    var seeder: UnknownField = null
    var pieceLength: Int? = null
    var numPieces: Int? = null
    var connections: Int? = null
    var errorCode: Int? = null
    var errorMessage: String? = null
    var followedBy: UnknownField = null
    var following: UnknownField = null
    var belongsTo: UnknownField = null
    var dir: String? = null
    var files: List<DownloadFile>? = null
    var bittorrent: UnknownField = null
    var verifiedLength: UnknownField = null
    var verifyIntegrityPending: UnknownField = null

    val filename: String? get() = files?.firstOrNull()?.let { File(it.path).name }

    val completed: Boolean
        get() {
            if (status != null && status != Aria2TaskStatus.COMPLETE) {
                return false
            }
            if (totalLength != null && totalLength == 0L) {
                return false
            }
            if (completedLength != null && completedLength == 0L) {
                return false
            }
            if (errorCode != null && errorCode != 0) {
                return false
            }
            if (totalLength != null && completedLength != null) {
                return totalLength == completedLength
            }

            return status == Aria2TaskStatus.COMPLETE || errorCode == 0
        }

    val percent
        get() = if (totalLength == null || completedLength == null) null else (completedLength!! * 10000.0 / totalLength!!).toInt() / 100.0
}