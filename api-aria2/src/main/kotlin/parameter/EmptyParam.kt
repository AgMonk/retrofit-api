package kot.gin.retrofit.aria2.parameter

class EmptyParam : RequestParam() {
    override fun build() = listOf<Any>()
}