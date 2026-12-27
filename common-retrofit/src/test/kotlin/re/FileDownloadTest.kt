package re

import kot.gin.retrofit.common.retrofit.service.FileDownloadService
import kotlin.test.Test

/**
 * @author BX-Gin
 * @since 2025/2/15 10:46
 */
class FileDownloadTest {
    private val fileDownloadService = FileDownloadService.build()

    @Test
    fun downloadTest() {
        FileDownloadService.sample()
    }

    @Test
    fun downloadSyncTest() {
        FileDownloadService.sampleSync()
    }
}