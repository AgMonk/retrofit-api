package kot.gin.retrofit.callback

import kot.gin.retrofit.exception.GF2Exception
import kot.gin.retrofit.response.base.GF2Res
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

/**
 * @author hjg71
 * @since 2026/4/29 16:44
 */
abstract class GF2Callback<T> : Callback<GF2Res<T>> {
    final override fun onResponse(
        call: Call<GF2Res<T>?>,
        res: Response<GF2Res<T>?>
    ) {
        try {
            val result = handleResponse(res)
            onSuccess(result)
            finally(call, result, null)
        } catch (e: GF2Exception) {
            handleException(e)
        }
    }

    abstract fun handleException(exception: GF2Exception)

    abstract fun onSuccess(data: T?)

    fun finally(call: Call<GF2Res<T>?>, res: T?, throwable: Throwable?) {

    }


    /**
     * 处理异常
     */
    final override fun onFailure(call: Call<GF2Res<T>?>, throwable: Throwable) {
        handleException(GF2Exception(-1, throwable.message, throwable))
        finally(call, null, throwable)
    }

    companion object {
        @Throws(GF2Exception::class)
        fun <T> handleResponse(res: Response<GF2Res<T>?>): T? {
            if (!res.isSuccessful) {
                throw GF2Exception(res.code(), res.message())
            } else {
                val body = res.body()
                if (body == null) {
                    return null
                } else {
                    if (body.code != 0) {
                        throw GF2Exception(body.code, body.message)
                    } else {
                        return body.data
                    }
                }
            }
        }
    }

}