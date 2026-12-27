package gf2

import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.enums.GameDataShowType
import kot.gin.retrofit.parameter.game.GameDataForm
import kot.gin.retrofit.parameter.game.HeroListForm
import kot.gin.retrofit.parameter.game.SetDisplayForm
import kot.gin.retrofit.parameter.game.SetHeroSeqForm
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/4/11 22:43
 */
class GameDataTest : TestBase() {
    val api = repo.gameDataApi

    @Test
    fun gameInfo() {
        api.gameInfo(GameDataForm()).printBody()
    }

    @Test
    fun setDisplay() {
        api.setDisplay(SetDisplayForm(GameDataShowType.BASE)).printBody()
    }

    @Test
    fun heroList() {
        api.heroList(HeroListForm()).printBody()
    }

    @Test
    fun setHeroSeq(){
        val ids = listOf(1057, 1047, 1052, 1027, 1044, 1009, 1025, 1039, 1066, 1065)
        val ids2 = listOf(1057, 1047, 1052)
        api.setHeroSeq(SetHeroSeqForm(ids)).printBody()
    }
}