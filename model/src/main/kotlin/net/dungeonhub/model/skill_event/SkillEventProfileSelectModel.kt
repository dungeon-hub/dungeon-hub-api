package net.dungeonhub.model.skill_event

import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.UpdateModel
import java.util.UUID

/**
 * Selects the SkyBlock profile of a participant of a [SkillEventModel].
 *
 * The bot sends this when a participant picks a profile in the management menu of the event
 * announcement. Profile selection is only possible while the event is still SCHEDULED.
 * Dashboard users don't send [userId] - their Discord id is resolved from the authentication
 * token instead.
 */
class SkillEventProfileSelectModel(
    var userId: Long? = null,
    var profileId: UUID? = null
) : UpdateModel<SkillEventParticipantModel> {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventProfileSelectModel::class.java).toJson(this)
    }
}
