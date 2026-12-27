package gf2

import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils.Companion.printBody
import kot.gin.retrofit.parameter.publish.DraftForm
import kot.gin.retrofit.parameter.publish.DraftIdForm
import kotlin.test.Test

/**
 * @author Gin
 * @since 2026/4/11 22:43
 */
class PublishTest : TestBase() {
    val api = repo.publishApi

    @Test
    fun draftList() {
        api.draftList().printBody()
    }

    @Test
    fun draftDetail() {
        val draftId = 12368
        val data = api.draftDetail(DraftIdForm(draftId)).execute().body()?.data ?: return
        data.printJson()

        api.draftSave(
            DraftForm(
                title = data.title,
                content = data.content + " abcd",
                categoryId = data.categoryId,
                pictures = data.pictureList,
                themeInfo = data.themeInfo,
                declare = data.declare,
                draftId = data.draftId,
                vote = data.voteInfo,
                aiContent = data.hasAi > 0,
            )
        ).printBody()

        api.draftDetail(DraftIdForm(draftId)).printBody()
    }

    @Test
    fun draftRemove() {
        val data = api.draftDetail(DraftIdForm(11156)).execute().body()?.data ?: return
        data.printJson()

        val draftId = api.draftSave(
            DraftForm(
                title = data.title,
                content = data.content + " abcd",
                categoryId = data.categoryId,
                pictures = data.pictureList ,
                themeInfo = data.themeInfo,
                declare = data.declare,
            )
        ).execute().body()?.data?.draftId ?: return

        api.draftRemove(DraftIdForm(draftId)).printBody()
    }

    @Test
    fun emojiList() {
        api.emojiList().printBody()
    }

    @Test
    fun publishCategory() {
        api.publishCategory().printBody()
    }

    @Test
    fun uploadSignature() {
        api.uploadSignature().printBody()
    }

    @Test
    fun refreshGraphicCode() {
        api.refreshGraphicCode().printBody()
    }
}