package net.dungeonhub.model.skill_event

import net.dungeonhub.enums.SkillEventResultReason
import net.dungeonhub.enums.SkillEventResultStatus
import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.UpdateModel
import java.time.Instant
import java.util.UUID

/**
 * Update data of a [SkillEventParticipantModel]. All fields are optional and only non-null values
 * are applied.
 *
 * This model is used by the bot to select a participant's profile and to persist the captured
 * starting and ending XP values and the finalized result of a participant.
 */
class SkillEventParticipantUpdateModel(
    var selectedProfileId: UUID? = null,
    var startingXp: Double? = null,
    var startingSnapshotAt: Instant? = null,
    var endingXp: Double? = null,
    var endingSnapshotAt: Instant? = null,
    var gainedXp: Double? = null,
    var resultStatus: SkillEventResultStatus? = null,
    var resultReason: SkillEventResultReason? = null
) : UpdateModel<SkillEventParticipantModel> {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventParticipantUpdateModel::class.java).toJson(this)
    }
}
