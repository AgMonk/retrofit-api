package test

import Common
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/6/17 09:15
 */
class IndexTest {


    @Test
    fun index() {
        val index = Common.factory().index.index()

        index.execute()
    }
}