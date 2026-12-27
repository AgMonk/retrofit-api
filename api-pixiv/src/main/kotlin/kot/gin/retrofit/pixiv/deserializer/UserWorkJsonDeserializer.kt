package kot.gin.retrofit.pixiv.deserializer

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.core.TreeNode
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ArrayNode
import com.fasterxml.jackson.databind.node.ObjectNode
import kot.gin.retrofit.pixiv.parameter.IllustType
import kot.gin.retrofit.pixiv.response.work.UserWork
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail

/**
 * @author BX-Gin
 * @since 2025/2/7 16:12
 */
class UserWorkJsonDeserializer : JsonDeserializer<UserWork>() {
    override fun deserialize(jsonParser: JsonParser?, p1: DeserializationContext?): UserWork? {
        val treeNode = jsonParser?.readValueAsTree<TreeNode>()?.takeIf { it.isObject } ?: return null
        val codec = jsonParser.codec

        // works节点
        val workList = workList(treeNode)?.takeIf { it.isNotEmpty() } ?: return null
        // 获取第一个作品的插图类型，并将其解析为IllustType对象
        val illustType = workList[0].get("illustType")
            ?.takeIf { it.isValueNode }
            ?.traverse(codec)
            ?.readValueAs(IllustType::class.java)

        // 创建并配置一个UserWork实例，用于汇总用户作品信息
        return UserWork().apply {
            // 从treeNode中获取total字段值，转换为Int类型，如果不存在或转换失败则默认为0
            total = treeNode.get("total")?.takeIf { it.isValueNode }?.toString()?.toIntOrNull()

            // 根据作品类型，将worksNode中的每个元素转换为相应的作品对象
            when (illustType) {
                IllustType.ILLUST -> {
                    // 如果是插画类型，将worksNode中的每个元素转换为插画对象
                    illusts = workList.mapNotNull { it.traverse(codec).readValueAs(IllustThumbnail::class.java) }
                }

                IllustType.MANGA -> {
                    // 如果是漫画类型，将worksNode中的每个元素转换为漫画对象
                    manga = workList.mapNotNull { it.traverse(codec).readValueAs(IllustThumbnail::class.java) }
                }

                else -> {
                    // 如果是其他类型，将worksNode中的每个元素转换为小说对象
                    novels = workList.mapNotNull { it.traverse(codec).readValueAs(NovelThumbnail::class.java) }
                }
            }
        }
    }

    companion object {
        /**
         * 根据给定的TreeNode节点，提取并返回其中的"works"信息作为JsonNode列表
         * 如果"works"不存在或者不是一个有效的ArrayNode或ObjectNode，则返回null
         *
         * @param treeNode 包含"works"信息的TreeNode节点
         * @return "works"信息的JsonNode列表，如果提取失败则返回null
         */
        fun workList(treeNode: TreeNode): List<JsonNode>? {
            // 尝试从treeNode中获取名为"works"的节点，如果不存在则返回null
            val works = treeNode.get("works") ?: return null

            // 判断"works"节点是否为ArrayNode类型，如果是则直接转换并返回其列表形式
            val arrayNode = works as? ArrayNode
            if (arrayNode != null) {
                return arrayNode.toList()
            }

            // 如果"works"节点不是ArrayNode类型，尝试将其作为ObjectNode类型进行处理
            val objectNode = works as? ObjectNode

            // 创建一个可变的JsonNode列表，用于存储ObjectNode中的元素
            val res = mutableListOf<JsonNode>()

            // 遍历ObjectNode中的元素，并将其添加到res列表中
            objectNode?.elements()?.forEach { res.add(it) }

            // 返回收集到的JsonNode列表
            return res
        }
    }
}