package kot.gin.retrofit.exhentai.enums

/**
 * 画廊类型
 * @author BX-Gin
 * @since 2025/2/12 17:28
 * @param text String
 * @param value Int
 * @constructor
 */
enum class GalleryType(val text: String, val value: Int) {
    DOUJINSHI("Doujinshi", 2),
    MANGA("Manga", 4),
    ARTIST_CG("Artist CG", 8),
    GAME_CG("Game CG", 16),
    WESTERN("Western", 512),
    NON_H("Non-H", 256),
    IMAGE_SET("Image Set", 32),
    COSPLAY("Cosplay", 64),
    ASIAN_PORN("Asian Porn", 128),
    MISC("Misc", 1),

    ;

    companion object {
        fun find(text: String): GalleryType? = entries.find { it.text.equals(text, true) }
    }

    /*
    * .ct1{background:#777777;border-color:#777777} /* misc */
.ct2{background:#9E2720;border-color:#9E2720} /* doujinshi */
.ct3{background:#DB6C24;border-color:#DB6C24} /* manga */
.ct4{background:#D38F1D;border-color:#D38F1D} /* artistcg */
.ct5{background:#6A936D;border-color:#617C63} /* gamecg */
.ct6{background:#325CA2;border-color:#325CA2} /* imageset*/
.ct7{background:#6A32A2;border-color:#6A32A2} /* cosplay */
.ct8{background:#A23282;border-color:#A23282} /* asianporn */
.ct9{background:#5FA9CF;border-color:#5FA9CF} /* nonh */
.cta{background:#AB9F60;border-color:#AB9F60} /* western */
    *
    * */
}