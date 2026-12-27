package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kotlin.test.Test

/**
 * @author hjg71
 * @since 2026/4/10 11:21
 */
class TaskTest : TestBase() {
    val api = repo.taskApi

    @Test
    fun commonSignIn() {
        api.commonSignIn().printBody()
    }

    @Test
    fun signInRecord() {
        api.signInRecord().printBody()
    }

    @Test
    fun signInHistory() {
        api.signInHistory().printBody()
    }

    @Test
    fun signInRepair() {
        api.signInRepair().printBody()
    }

    @Test
    fun getCurrentTaskList() {
        api.getCurrentTaskList().printBody()
    }

    @Test
    fun scoreLog() {
        api.scoreLog().printBody()
    }
}
