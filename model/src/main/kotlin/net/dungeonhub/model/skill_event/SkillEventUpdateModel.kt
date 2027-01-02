package net.dungeonhub.model.skill_event

import net.dungeonhub.enums.SkillEventStatus
import net.dungeonhub.enums.SkillEventType
import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.UpdateModel
import java.time.Instant

/**
 * Update data of a [SkillEventModel]. All fields are optional and only non-null values are applied.
 *
 * Setting [status] to `Cancelled` cancels a scheduled or active event.
 * [discordEventId] is set by the bot after it created the native Discord event. The announcement
 * message is tracked through the static message of type `SkillEventPanel` instead.
 */
class SkillEventUpdateModel(
    var name: String? = null,
    var skill: SkillEventType? = null,
    var startAt: Instant? = null,
    var durationMinutes: Long? = null,
    var channelId: Long? = null,
    var status: SkillEventStatus? = null,
    var discordEventId: Long? = null
) : UpdateModel<SkillEventModel> {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventUpdateModel::class.java).toJson(this)
    }
}
