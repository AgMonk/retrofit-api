package kot.gin.retrofit.response.game

import kot.gin.retrofit.enums.GameDataShowType

/**
 * 游戏数据-玩家信息
 * @property avatar 头像
 * @property gameUid 游戏id
 * @property guildName 公会名称
 * @property level 等级
 * @property nickName 昵称
 * @property showBase 是否显示基础信息
 * @property showHero 是否显示持有角色信息
 * @property showStage 是否显示战绩信息
 * @property showTheme 是否显示主题活动信息
 * @property privacyList 隐私设置列表
 * @author Gin
 * @since 2026/4/12 01:54
 */

class UserInfo {
    var avatar: String = ""
    var gameUid: Int = 0
    var guildName: String = ""
    var level: Int = 0
    var nickName: String = ""
    var showBase: Boolean = false
    var showHero: Boolean = false
    var showStage: Boolean = false
    var showTheme: Boolean = false

    val privacyList :List<GameDataPrivacy>
        get() = listOf(
            GameDataPrivacy("基础信息", GameDataShowType.BASE, showBase),
            GameDataPrivacy("角色信息", GameDataShowType.HERO, showHero),
            GameDataPrivacy("战绩信息", GameDataShowType.STAGE, showStage),
            GameDataPrivacy("主题活动", GameDataShowType.THEME, showTheme)
        )
}


/*{
            "avatar": "https://community-cdn.exiliumgf.com/prod/image/1767950999971.png",
            "game_uid": 71264,
            "guild_name": "少前理论及周边",
            "level": 60,
            "nick_name": "银之石",
            "show_base": true,
            "show_hero": true,
            "show_stage": true,
            "show_theme": true
        }*/