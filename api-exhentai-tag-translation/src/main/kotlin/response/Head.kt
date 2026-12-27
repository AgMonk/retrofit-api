package kot.gin.retrofit.exhentai.tagtranslation.response

import kot.gin.retrofit.common.retrofit.utils.Zdt

/**
 * @author BX-Gin
 * @since 2025/2/17 10:33
 */
class Head {
    var author: Author = Author()
    var committer: Committer = Committer()
    var message: String = ""
    var sha: String = ""

    class Author {
        var email: String = ""
        var name: String = ""
        var `when` by Zdt()
    }

    class Committer {
        var email: String = ""
        var name: String = ""
        var `when` by Zdt()
    }
}
