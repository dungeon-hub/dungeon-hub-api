package net.dungeonhub.model.skill_event

import net.dungeonhub.enums.SkillEventType
import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.CreationModel
import java.time.Instant

/**
 * Creation data of a [SkillEventModel].
 *
 * [skill] is the Hypixel SkyBlock skill the event competes in.
 * [startAt] is the UTC start time of the event, [durationMinutes] its length in minutes.
 * [channelId] is the Discord channel the bot posts the announcement message with the
 * join/leave buttons into.
 */
class SkillEventCreationModel(
    var name: String,
    var skill: SkillEventType,
    var startAt: Instant,
    var durationMinutes: Long,
    var channelId: Long
) : CreationModel {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventCreationModel::class.java).toJson(this)
    }
}
