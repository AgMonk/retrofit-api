package test

import BaseTest
import com.fasterxml.jackson.core.type.TypeReference
import kot.gin.retrofit.aria2.enums.Aria2Method.*
import kot.gin.retrofit.aria2.parameter.method.SingleGidParam
import kot.gin.retrofit.aria2.parameter.method.TellStatusParam
import kot.gin.retrofit.aria2.parameter.method.TellStoppedParam
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiCallRequest
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiStatusRequest
import kot.gin.retrofit.aria2.response.DownloadTask
import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test

/**
 * @author BX-Gin
 * @since 2025/2/19 15:08
 */
class AriaTest : BaseTest() {
    private val api = repository.api
    private val multiCallApi = repository.multiCallApi

    /**
     * 标准示范， 如果你 **知道** 哪个Method应该对应哪个Param，一般来说 Method名后加"Param"即为对应的参数类
     * @return Unit
     */
    @Test
    @Tag("current")
    fun removeDownloadResultTest() {

        api.taskList(TellStopped.toRequest()).execute()
            .body()?.result?.firstOrNull { it.completed }?.apply { this.printJson() }
            ?.gid
            ?.apply { api.string(RemoveDownloadResult.toRequest(SingleGidParam(this))).printBody() }
    }


    @Test
    fun tellActiveTest() {
        api.taskList(TellActive.toRequest()).printBody()
    }

    @Test
    fun tellWaitingTest() {
        api.taskList(TellWaiting.toRequest()).printBody()
    }

    @Test
    fun tellStoppedTest() {
        api.taskList(TellStopped.toRequest()).printBody()
    }

    @Test
    fun pauseTest() {
        api.taskList(TellActive.toRequest()).execute().body()
            ?.result?.firstOrNull()?.let {
                api.string(Pause.toRequest(SingleGidParam(it.gid!!))).execute().body().printJson()
            }
    }

    @Test
    fun unpauseTest() {
        api.taskList(TellWaiting.toRequest()).execute().body()
            ?.result?.firstOrNull()?.let {
                api.string(Unpause.toRequest(SingleGidParam(it.gid!!))).execute().body().printJson()
            }
    }

    @Test
    fun pauseAllTest() {
        api.string(PauseAll.toRequest()).execute().body().printJson()
    }

    @Test
    fun unpauseAllTest() {
        api.string(UnpauseAll.toRequest()).execute().body().printJson()
    }

    @Test
    fun getOptionTest() {
        api.taskList(TellStopped.toRequest()).execute().body()
            ?.result?.firstOrNull()?.let {
                it.printJson()
                val option = api.getOption(GetOption.toRequest(SingleGidParam(it.gid!!))).execute().body()?.result

                option?.apply {
                    println("out = ${out}")
                    println("dir = ${dir}")
                    println("referer = ${referer}")
                    println("httpsProxy = ${httpsProxy}")
                    // option.printJson()
                }
            }

    }

    @Test
    fun tellStatusTest() {
        api.taskList(TellStopped.toRequest(TellStoppedParam(0, 10))).execute().body()
            ?.result?.firstOrNull()?.let {
                api.tellStatus(TellStatus.toRequest(TellStatusParam(it.gid!!))).printBody()
            }
    }

    @Test
    fun getGlobalStatTest() {
        api.getGlobalStat(GetGlobalStat.toRequest()).printBody()
    }

    @Test
    fun purgeDownloadResultTest() {
        api.post(PurgeDownloadResult.toRequest()).printBody()
    }

    @Test
    fun multicallTest() {
        val response = multiCallApi.multiCall(
            Aria2MultiCallRequest(
                listOf(
                    TellStopped.toSubRequest(),
                    TellActive.toSubRequest(),
                )
            )
        ).execute().body() ?: return

        response.readResult(0, object : TypeReference<List<List<DownloadTask>>>() {})?.flatten().printJson()
    }

    @Test
    fun allTasksTest() {
        multiCallApi.allTasks().printBody()
    }

    @Test
    fun multiStatusTest() {
        multiCallApi.multiStatus(Aria2MultiStatusRequest(listOf("123", "a0bc25778f9b46be"), listOf("gid"))).printBody()
    }
}