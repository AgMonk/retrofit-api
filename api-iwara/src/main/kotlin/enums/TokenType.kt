package kot.gin.retrofit.iwara.enums

enum class TokenType {
    ACCESS_TOKEN,
    REFRESH_TOKEN,

    ;

    companion object {
        fun find(name: String) = entries.first { name.equals(it.name, true) }
    }
}