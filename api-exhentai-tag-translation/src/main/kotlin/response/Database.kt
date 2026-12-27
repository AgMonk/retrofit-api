package kot.gin.retrofit.exhentai.tagtranslation.response

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import kot.gin.retrofit.common.retrofit.utils.StreamProgress
import kot.gin.retrofit.common.retrofit.utils.StreamProgress.Companion.copyToWithProgress
import kot.gin.retrofit.exhentai.tagtranslation.output.ExTagData
import kot.gin.retrofit.exhentai.tagtranslation.response.Database.Companion.FILENAME
import kot.gin.retrofit.github.repository.GithubApiRepository
import kot.gin.retrofit.github.repository.GithubAssetRepository
import kot.gin.retrofit.github.repository.GithubAssetRepository.Companion.HOST
import kot.gin.retrofit.github.repository.GithubAssetRepository.Companion.PROXY_HOST
import kot.gin.retrofit.github.response.releases.GithubRelease
import kot.gin.retrofit.github.utils.FileUtils.Companion.gunzip
import okhttp3.OkHttpClient
import java.io.File

/**
 * 数据库，用于解析 db.full.json.gz [FILENAME] 文件
 * @author BX-Gin
 * @since 2025/2/17 10:26
 */
class Database {
    var version = 0
    var repo = ""
    var head: Head = Head()
    var data: List<NamespaceData<ExTag>> = listOf()

    /**
     * 将嵌套的数据结构转换为扁平化的列表
     *
     * 此函数通过flatMap操作符对data属性中的每个命名空间数据（ns）进行转换和合并
     * 对于每个命名空间数据，它会进一步映射其内部的data列表到一个新的列表中，
     * 新列表中的每个元素都包装成了一个ExTagData对象，保留了原始的命名空间信息和元素信息
     *
     * @return 返回一个扁平化的列表，包含了所有命名空间中的数据元素，每个元素都封装为ExTagData对象
     */
    fun flat() = data.flatMap { ns ->
        ns.data.map { e -> ExTagData(ns.namespace, e) }
    }

    companion object {
        const val OWNER = "EhTagTranslation"
        const val REPO = "Database"
        const val FILENAME = "db.full.json.gz"

        /**
         * 获取指定仓库的发布列表
         *
         * 此函数通过调用GithubApiRepository中的releasesApi来获取指定仓库的所有发布信息
         * 它使用了OkHttpClient作为HTTP客户端进行网络请求，并利用分页机制来管理大量数据
         *
         * @param client 配置好的OkHttpClient实例，用于发送网络请求, 通常需要使用代理访问
         * @param page 页码，默认值为1，表示从第一页开始
         * @param size 每页的大小，默认值为30，表示每页最多返回30条记录
         *
         * @return 返回指定仓库的发布列表，具体返回类型取决于GithubApiRepository的releasesApi.list方法的返回值
         */
        fun list(
            client: OkHttpClient = OkHttpClient(),
            page: Int = 1,
            size: Int = 30,
        ) = GithubApiRepository(client = client).releasesApi.list(owner = OWNER, repo = REPO, page = page, size = size).execute().body()

        /**
         * 获取GitHub仓库的最新发布版本信息
         *
         * 此函数通过OkHttpClient实例来执行HTTP请求，以获取指定GitHub仓库的最新发布版本信息
         * 它使用了GithubApiRepository类来处理API请求的细节，体现了单一职责原则，提高了代码的可维护性
         *
         * @param client OkHttpClient的实例，用于执行网络请求默认为OklHttp的实例，但在调用时可以提供自定义实例
         *               这允许在不同环境下（如单元测试）使用不同的网络客户端配置
         * @return 返回指定GitHub仓库的最新发布版本信息的响应体这通常是一个包含最新版本详细信息的JSON对象
         */
        fun latest(client: OkHttpClient = OkHttpClient()) = GithubApiRepository(client = client).releasesApi.latest(owner = OWNER, repo = REPO).execute().body()

        /**
         * 下载指定 tagName 的 [FILENAME] 文件，解压后返回
         * @param tagName 标签名: [GithubRelease.tagName]
         * @param tempDir 保存文件的临时目录
         * @param baseUrl 域名前缀，可填写代理域名，如: [PROXY_HOST]
         * @param client HTTP客户端，默认为OklHttp实例，如果使用了代理域名，可以不添加代理服务器
         * @param onProgress 下载进度回调，无默认值这是一个函数类型参数，用于在下载过程中报告进度
         * @return JSON文件
         */
        fun download(
            tagName: String,
            tempDir: File,
            baseUrl: String = HOST,
            client: OkHttpClient = OkHttpClient(),
            onProgress: (StreamProgress) -> Unit = {},
        ): File {
            // 创建一个File对象，用于保存下载的压缩文件
            val gzFile = File(tempDir, FILENAME)
            gzFile.parentFile?.mkdirs()
            if (gzFile.exists()) gzFile.delete()

            // 通过GitHubAssetRepository对象下载文件
            GithubAssetRepository(baseUrl = baseUrl, client = client).assetApi
                .download(OWNER, REPO, tagName, FILENAME).execute().body()
                // 将下载的流复制到文件中，并报告进度
                ?.apply { byteStream().copyToWithProgress(contentLength(), gzFile.outputStream(), onProgress = onProgress) }

            // 将下载的压缩文件解压
            val jsonFile = gzFile.gunzip()
            // 删除原始的压缩文件
            gzFile.delete()
            // 返回解压后的文件
            return jsonFile
        }

        /**
         * 使用ObjectMapper解析JSON字符串为Database对象
         * 此函数通过传递一个JSON字符串和一个可选的ObjectMapper实例来解析JSON字符串
         * ObjectMapper使用JavaTimeModule以支持Java时间类的序列化和反序列化
         *
         * @param text JSON格式的字符串
         * @param objectMapper ObjectMapper实例，用于JSON处理，默认为ObjectMapper()
         * @return Database对象，由JSON字符串解析而来
         */
        fun parse(text: String, objectMapper: ObjectMapper = ObjectMapper()): Database =
            objectMapper.registerModule(JavaTimeModule()).readValue(text, Database::class.java)

        /**
         * 使用ObjectMapper解析文件中的JSON内容为Database对象
         * 此函数通过传递一个文件和一个可选的ObjectMapper实例来解析文件中的JSON内容
         * ObjectMapper使用JavaTimeModule以支持Java时间类的序列化和反序列化
         *
         * @param file 包含JSON内容的文件
         * @param objectMapper ObjectMapper实例，用于JSON处理，默认为ObjectMapper()
         * @return Database对象，由文件中的JSON内容解析而来
         */
        fun parse(file: File, objectMapper: ObjectMapper = ObjectMapper()): Database =
            objectMapper.registerModule(JavaTimeModule()).readValue(file, Database::class.java)
    }
}
