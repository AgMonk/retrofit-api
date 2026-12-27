package test

import BaseTest
import kot.gin.retrofit.aria2.enums.Aria2Method.TellStopped
import kot.gin.retrofit.aria2.parameter.method.TellStoppedParam
import kot.gin.retrofit.aria2.parameter.request.Aria2Request
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import org.junit.jupiter.api.Test

/**
 * @author BX-Gin
 * @since 2025/2/19 15:08
 */
class Sample : BaseTest() {
    private val api = repository.api

    /**
     * 标准示范， 如果你 **知道** 哪个Method应该对应哪个Param，一般来说 Method名后加"Param"即为对应的参数类
     * @return Unit
     */
    @Test
    fun sample() {
        val params = TellStoppedParam(0, 10).build()
        api.post(Aria2Request(TellStopped, params)).printBody()
    }

    /**
     * 简便示范： 如果你 **不知道** 哪个Method应该对应哪个Param
     * @return Unit
     */
    @Test
    fun simpleSample() {
        api.post(TellStopped.toRequest(TellStoppedParam(0, 10))).printBody()
    }

    /**
     * 原始调用示范
     * @return Unit
     */
    @Test
    fun rawSample() {
        api.post(Aria2Request("aria2.tellStopped", listOf(0, 10))).printBody()
    }
}