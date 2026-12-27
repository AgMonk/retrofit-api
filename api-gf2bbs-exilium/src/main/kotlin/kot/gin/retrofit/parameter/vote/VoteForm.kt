package kot.gin.retrofit.parameter.vote

/**
 * @author Gin
 * @since 2026/5/28 22:45
 */
data class VoteForm(
    val topicId: Int,
    var voteId: Int,
    val optionIds: List<Int>,
)
