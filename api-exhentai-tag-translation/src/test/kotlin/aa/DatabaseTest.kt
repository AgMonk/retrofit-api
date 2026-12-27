package aa

import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.repository.ApiRepository.Companion.defaultClient
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.proxy
import kot.gin.retrofit.exhentai.tagtranslation.response.Database
import kot.gin.retrofit.github.repository.GithubAssetRepository.Companion.PROXY_HOST
import java.io.File
import kotlin.test.Test


/**
 * @author BX-Gin
 * @since 2025/2/17 12:11
 */
class DatabaseTest {
    @Test
    fun test() {
        println("[DEBUG] 查询最新版本")
        val latest = Database.latest(defaultClient().newBuilder().proxy(proxy()).build()) ?: return

        println("[DEBUG] latest = ${latest.tagName}")

        println("下载最新版本")
        val file = Database.download(
            tagName = latest.tagName,
            tempDir = File(System.getProperty("java.io.tmpdir")),
            baseUrl = PROXY_HOST
        ) {
            println("[DEBUG] ${latest.tagName} ${it.text}")
        }
        println("[DEBUG] 解析数据库")

        val database = Database.parse(file)

        println("[DEBUG] 输出部分数据")
        val list = database.flat()

        list.subList(200, 250).printJson()
    }
}