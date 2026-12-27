package kot.gin.retrofit.response.publish

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils
import kot.gin.retrofit.utils.secToZdt
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

/**
 * 上传图片时使用的签名
 * @property accessId 阿里云访问ID
 * @property host 阿里云上传域名
 * @property cdnHost 阿里云CDN域名
 * @property expire 过期时间, 目前获取一次有效时间10分钟
 * @property signature 签名
 * @property dir 上传目录
 * @property callback 上传回调
 * @property policy 策略
 * @author hjg71
 * @since 2026/4/16 09:06
 */
class UploadSignature {
    @set:JsonAlias("accessid")
    var accessId: String = ""
    var host: String = ""
    var cdnHost: String = ""
    var expire: Long = 0
    var signature: String = ""
    var policy: String = ""
    var dir: String = ""
    var callback: String = ""


    @get:JsonFormat(pattern = DateTimeUtils.DEFAULT_DATE_TIME_PATTERN)
    val expireDateTime get() = expire.secToZdt()

    /**
     * 构造上传使用的Body
     * @param file File
     * @return MultipartBody
     */
    fun buildBody(file: File, filename: String = "") = MultipartBody.Builder()
        .setType(MultipartBody.FORM)
        .addFormDataPart("name", file.name)
        .addFormDataPart("key", if (filename.isNotEmpty()) "prod/$filename" else "prod/\${filename}")
//        .addFormDataPart("key", "$dir${file.name}")
        .addFormDataPart("policy", policy)
        .addFormDataPart("OSSAccessKeyId", accessId)
        .addFormDataPart("success_action_status", "200")
        .addFormDataPart("signature", signature)
        .addFormDataPart("file", file.name, file.asRequestBody("application/octet-stream".toMediaTypeOrNull()))
        .addFormDataPart("callback", callback)
        .build()

    // 响应范例
    // {
    //        "accessid": "<accessId>",
    //        "host": "https://sunborn-community.oss-cn-beijing.aliyuncs.com",
    //        "cdn_host": "https://community-cdn.exiliumgf.com",
    //        "expire": 0,
    //        "signature": "<signature>",
    //        "policy": "",
    //        "dir": "prod/",
    //        "callback": ""
    //    }
}