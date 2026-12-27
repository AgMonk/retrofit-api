package kot.gin.retrofit.pixiv.deserializer

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.core.TreeNode
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.node.ArrayNode
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail
import kot.gin.retrofit.pixiv.response.work.work.WorkThumbnail

/**
 * @author BX-Gin
 * @since 2025/2/12 10:27
 */
class PickupJsonDeserializer : JsonDeserializer<List<WorkThumbnail>>() {
    override fun deserialize(p: JsonParser?, ctxt: DeserializationContext?): List<WorkThumbnail> {
        val treeNode = p?.readValueAsTree<TreeNode>()?.takeIf { it.isArray } as? ArrayNode ?: return listOf()

        return treeNode.mapNotNull {
            val type = it["type"]?.textValue() ?: return@mapNotNull null
            val jsonParser = it.traverse(p.codec)
            when (type) {
                "illust" -> jsonParser.readValueAs(IllustThumbnail::class.java)
                "novel" -> jsonParser.readValueAs(NovelThumbnail::class.java)
                else -> null
            }
        }
    }
}
