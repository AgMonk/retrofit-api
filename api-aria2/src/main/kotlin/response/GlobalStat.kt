package kot.gin.retrofit.aria2.response

/**
 * @author BX-Gin
 * @since 2025/2/20 11:28
 */
class GlobalStat {
    var downloadSpeed = 0
    var numActive = 0
    var numStopped = 0
    var numStoppedTotal = 0
    var numWaiting = 0
    var uploadSpeed = 0

    val total
        get() = numActive + numWaiting + numStopped
}