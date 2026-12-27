package kot.gin.retrofit.response.game

/**
 * 游戏数据-战绩
 * @property kuobianStage 扩编实练
 * @property towerStage 峰值推定
 * @property weekCommon 要塞伯爵常规
 * @property weekSpecial 歧路挑战
 * @property darkZone 异位冲突
 * @property endlessTower 迭代回廊
 * @property guildBattle 尘烟前线
 * @property guildwarPoint 拓界征途
 * @property rougeSeason 遗珍回收
 * @property simCombat 极限峰值
 * @author Gin
 * @since 2026/4/12 01:54
 */

class StageInfo {
    var kuobianStage: KuobianStage = KuobianStage()
    var towerStage: TowerStage = TowerStage()
    var weekCommon: WeekCommon = WeekCommon()
    var weekSpecial: List<WeekSpecial> = listOf()

    var darkZone: CommonStage = CommonStage()
    var endlessTower: CommonStage = CommonStage()
    var guildBattle: CommonStage = CommonStage()
    var guildwarPoint: CommonStage = CommonStage()
    var simCombat: CommonStage = CommonStage()
    var rougeSeason: List<CommonStage> = listOf()


    /**
     * 战绩-歧路挑战
     */

    class WeekSpecial {
        var caseId: Int = 0
        var name: String = ""
        var showPic: String = ""
        var stageCode: String = ""
        var stageName: String = ""
        var stayStage: Int = 0
        /*响应范例：
        * {
                    "case_id": 1,
                    "name": "要塞伯爵-歧路",
                    "show_pic": "https://community.cdn.sunborngame.com/prod/stage/要塞伯爵歧路.png",
                    "stage_code": "OB-1-3",
                    "stage_name": "逐锐III",
                    "stay_stage": 72903
                }*/
    }


    class WeekCommon {
        var maxScore: Int = 0
        var name: String = ""
        var showPic: String = ""
        var stageRank: Int = 0

        /* 响应范例：{
                "max_score": 73800,
                "name": "要塞伯爵常规",
                "show_pic": "https://community.cdn.sunborngame.com/prod/stage/要塞伯爵常规.png",
                "stage_rank": 8
            }*/
    }

    /**
     * 战绩-峰值推定
     */

    class TowerStage {
        var caseId: Int = 0
        var completePercent: Int = 0
        var name: String = ""
        var showPic: String = ""
        var stageCode: String = ""
        var stageName: String = ""
        var stayStage: Int = 0
        /*{
                "case_id": 27,
                "complete_percent": 100,
                "name": "峰值推定",
                "show_pic": "https://community.cdn.sunborngame.com/prod/stage/扩编实练.png",
                "stage_code": "OD29-SG3",
                "stage_name": "激化阶群·子群3",
                "stay_stage": 210203
            }*/
    }


    class KuobianStage {
        var caseId: Int = 0
        var name: String = ""
        var showPic: String = ""
        var stageCode: String = ""
        var stageName: String = ""
        var stayStage: Int = 0
        var stayTime: Int = 0
        /*{
            "case_id": 56,
            "name": "扩编实练",
            "show_pic": "https://community-cdn.exiliumgf.com/prod/image/1767951627663.png",
            "stage_code": "EM-56-11",
            "stage_name": "实练关卡XI",
            "stay_stage": 285701
        }*/
    }

    /**
     * 通用结构：异位冲突、迭代回廊、尘烟前线、拓界征途、遗珍回收、极限峰值
     */
    class CommonStage {
        var completePercent: Int = 0
        var name: String = ""
        var showPic: String = ""
        var stageName: String = ""
    }
}