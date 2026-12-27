package kot.gin.retrofit.response.task

/**
 * 任务信息
 * @property taskName 任务名称
 * @property taskContext 任务描述
 * @property completeCount 已完成次数
 * @property maxCompleteCount 最大完成次数
 * @property completed 任务是否完成
 * @author hjg71
 * @since 2026/4/10 13:39
 */

class TaskInfo {
    var taskName: String = ""
    var taskContext: String = ""
    var completeCount: Int = 0
    var maxCompleteCount: Int = 0

    val completed: Boolean
        get() = completeCount == maxCompleteCount

    /**
     * 任务响应
     * @property dailyTask 每日任务
     * @property moreTask 更多任务
     * @author hjg71
     * @since 2026/4/10 13:39
     */

    class Body {
        var dailyTask: List<TaskInfo> = listOf()
        var moreTask: List<TaskInfo> = listOf()
    }
}

//响应范例
/*{
    "task_name": "浏览帖子",
    "task_context": "单次+15经验，完成3次后+40积分",
    "complete_count": 3,
    "max_complete_count": 3
}*/