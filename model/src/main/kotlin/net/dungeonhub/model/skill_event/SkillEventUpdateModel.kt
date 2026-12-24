package net.dungeonhub.model.skill_event

import net.dungeonhub.enums.SkillEventStatus
import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.UpdateModel
import java.time.Instant

/**
 * Update data of a [SkillEventModel]. All fields are optional and only non-null values are applied.
 *
 * Setting [status] to `CANCELLED` cancels a scheduled or active event.
 * [discordMessageId] and [discordEventId] are set by the bot after it posted the announcement
 * message and created the native Discord event.
 */
class SkillEventUpdateModel(
    var name: String? = null,
    var skill: String? = null,
    var startAt: Instant? = null,
    var durationMinutes: Long? = null,
    var channelId: Long? = null,
    var status: SkillEventStatus? = null,
    var discordMessageId: Long? = null,
    var discordEventId: Long? = null
) : UpdateModel<SkillEventModel> {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventUpdateModel::class.java).toJson(this)
    }
}
