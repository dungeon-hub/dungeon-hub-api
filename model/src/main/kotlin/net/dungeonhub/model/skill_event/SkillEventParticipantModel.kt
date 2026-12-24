package net.dungeonhub.model.skill_event

import net.dungeonhub.enums.SkillEventResultReason
import net.dungeonhub.enums.SkillEventResultStatus
import net.dungeonhub.model.discord_user.DiscordUserModel
import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.Model
import java.time.Instant
import java.util.UUID

/**
 * A participant of a [SkillEventModel], associated with a Discord user and their Hypixel player.
 *
 * The starting and ending XP values are captured by the bot from historical profile snapshots.
 * The finalized result is persisted so that finished leaderboards stay stable.
 */
class SkillEventParticipantModel(
    val id: Long,
    val event: SkillEventModel,
    val user: DiscordUserModel,
    val uuid: UUID,
    val preferredProfileId: UUID?,
    val joinedAt: Instant,
    val startingXp: Double?,
    val startingSnapshotAt: Instant?,
    val startingProfileId: UUID?,
    val endingXp: Double?,
    val endingSnapshotAt: Instant?,
    val gainedXp: Double?,
    val resultStatus: SkillEventResultStatus,
    val resultReason: SkillEventResultReason?
) : Model {
    companion object {
        fun fromJson(json: String): SkillEventParticipantModel {
            return MoshiService.moshi.adapter(SkillEventParticipantModel::class.java).fromJson(json)!!
        }
    }
}
