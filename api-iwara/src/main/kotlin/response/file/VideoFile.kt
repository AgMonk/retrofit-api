package kot.gin.retrofit.iwara.response.file

import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * 视频文件
 * @author BX-Gin
 * @since 2025/2/18 16:41
 * @property id String
 * @property name 清晰度
 * @property type String
 * @property src VideoFile.Src
 * @property createdAt ZonedDateTime?
 * @property updatedAt ZonedDateTime?
 * @constructor
 */
class VideoFile {
    var id: String = ""
    var name: String = ""
    var type: String = ""
    var src: Src = Src()

    var createdAt by Zdt()
    var updatedAt by Zdt()

    /**
     * @property download 下载地址
     * @property view 播放地址
     * @constructor
     */
    class Src {
        var download: String =
            ""
        var view: String =
            ""
    }
}