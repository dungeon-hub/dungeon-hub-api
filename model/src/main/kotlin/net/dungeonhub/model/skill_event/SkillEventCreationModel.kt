package net.dungeonhub.model.skill_event

import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.CreationModel
import java.time.Instant

/**
 * Creation data of a [SkillEventModel].
 *
 * [skill] is the name of a Hypixel SkyBlock skill (for example `Farming`).
 * [startAt] is the UTC start time of the event, [durationMinutes] its length in minutes.
 * [channelId] is the Discord channel the bot posts the announcement message with the
 * join/leave buttons into.
 */
class SkillEventCreationModel(
    var name: String,
    var skill: String,
    var startAt: Instant,
    var durationMinutes: Long,
    var channelId: Long
) : CreationModel {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventCreationModel::class.java).toJson(this)
    }
}
