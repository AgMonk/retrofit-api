package kot.gin.retrofit.pixiv.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 检索范围
 * @author BX-Gin
 * @since 2025/2/6 10:11
 */
class SearchScope {
    enum class Illust : PValue {
        /**
         * 默认，标签部分一致
         */
        S_TAG,

        /**
         * 标签，完全一致
         */
        S_TAG_FULL,

        /**
         * 标题、说明文字
         */
        S_TC,
        ;

        override fun parameterValue() = name.lowercase()
    }

    enum class Novel : PValue {
        /**
         * 默认，标签、标题、说明文字
         */
        S_TAG,

        /**
         * 标签、部分一致
         */
        S_TAG_ONLY,

        /**
         * 标签，完全一致
         */
        S_TAG_FULL,

        /**
         * 正文
         */
        S_TC,
        ;

        override fun parameterValue() = name.lowercase()
    }

}