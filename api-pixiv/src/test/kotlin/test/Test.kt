package test

import org.junit.jupiter.api.Test
import java.io.File

/**
 * @author Gin
 * @since 2025/2/9 01:11
 */
class Test {

    @Test
    fun test() {
        val dir = File("temp")
        println(dir.listFiles()?.map { it.name.split("：")[0].toInt() }?.joinToString(","))

    }

}