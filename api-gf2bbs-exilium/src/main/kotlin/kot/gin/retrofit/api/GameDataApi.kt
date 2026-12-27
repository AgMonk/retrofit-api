package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.game.GameDataForm
import kot.gin.retrofit.parameter.game.HeroListForm
import kot.gin.retrofit.parameter.game.SetDisplayForm
import kot.gin.retrofit.parameter.game.SetHeroSeqForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.game.GameData
import kot.gin.retrofit.response.game.HeroInfo
import kot.gin.retrofit.response.game.SetDisplayResult
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * 游戏数据接口
 * @author Gin
 * @since 2026/4/11 22:36
 */
interface GameDataApi {
    /**
     * 查询游戏数据
     */
    @POST("/community/game/info")
    fun gameInfo(@Body form: GameDataForm = GameDataForm()): GF2Call<GameData>

    /**
     * 修改游戏数据的公开状态
     */
    @POST("/community/game/set_display")
    fun setDisplay(@Body form: SetDisplayForm): GF2Call<SetDisplayResult>

    /**
     * 查询当前账号的角色列表
     */
    @POST("/community/game/hero_list")
    fun heroList(@Body form: HeroListForm): GF2Call<HeroInfo.P>

    /**
     * 设置公开的角色和顺序
     */
    @POST("/community/game/set_hero_seq")
    fun setHeroSeq(@Body form: SetHeroSeqForm): GF2Call<Void>
}