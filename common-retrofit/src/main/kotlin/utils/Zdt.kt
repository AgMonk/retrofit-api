package kot.gin.retrofit.common.retrofit.utils

import java.time.ZoneId
import java.time.ZonedDateTime
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * 委托类，统一处理 ZonedDateTime的时区问题
 * @author BX-Gin
 * @since 2025/2/10 13:40
 */
class Zdt : ReadWriteProperty<Any, ZonedDateTime?> {
    private var value: ZonedDateTime? = null
    override fun getValue(thisRef: Any, property: KProperty<*>): ZonedDateTime? {
        return value
    }

    override fun setValue(thisRef: Any, property: KProperty<*>, value: ZonedDateTime?) {
        this.value = value?.withZoneSameInstant(ZoneId.systemDefault())
    }
}