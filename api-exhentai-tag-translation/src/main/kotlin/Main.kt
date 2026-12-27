package kot.gin.retrofit.exhentai.tagtranslation

import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.exhentai.tagtranslation.output.ExTagData
import kot.gin.retrofit.exhentai.tagtranslation.response.Database
import java.io.File

/**
 * @author BX-Gin
 * @since 2025/2/17 09:44
 */
fun main() {
    println("Hello World!")

    val file = File("temp", "db.full.json")

    val database = Database.parse(file)

    // val flat = database.flat()

    val count = 10


    database.data.flatMap { ns ->
        ns.data.map { e -> ExTagData(ns.namespace, e) }
    }.printJson()
}