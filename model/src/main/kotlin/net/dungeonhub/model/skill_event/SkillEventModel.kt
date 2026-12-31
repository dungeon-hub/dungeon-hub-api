package net.dungeonhub.model.skill_event

import net.dungeonhub.enums.SkillEventStatus
import net.dungeonhub.enums.SkillEventType
import net.dungeonhub.model.discord_server.DiscordServerModel
import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.UpdateableModel
import java.time.Instant

/**
 * A temporary Hypixel SkyBlock skill competition of a Discord server.
 *
 * [skill] is the Hypixel SkyBlock skill the event competes in.
 * [channelId] is the Discord channel the bot posts the announcement message with the
 * join/leave buttons into. The announcement message is managed as a static message of type
 * `SkillEventPanel` whose object id is the event id. All timestamps are UTC.
 */
class SkillEventModel(
    val id: Long,
    val discordServer: DiscordServerModel,
    val name: String,
    val skill: SkillEventType,
    val status: SkillEventStatus,
    val createdAt: Instant,
    val startAt: Instant,
    val endAt: Instant,
    val createdBy: Long,
    val channelId: Long,
    val discordEventId: Long?
) : UpdateableModel<SkillEventUpdateModel, SkillEventModel> {
    companion object {
        fun fromJson(json: String): SkillEventModel {
            return MoshiService.moshi.adapter(SkillEventModel::class.java).fromJson(json)!!
        }
    }

    override fun getUpdateModel(): SkillEventUpdateModel {
        return SkillEventUpdateModel()
    }
}
