package net.dungeonhub.model.skill_event

import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.CreationModel
import java.util.UUID

/**
 * Identifies the Discord user that joins or leaves a skill event.
 *
 * The bot sends this when a user clicks the join/leave button of an event announcement.
 * Dashboard users don't send it - their Discord id is resolved from the authentication token.
 *
 * When joining, [profileId] selects the SkyBlock profile the user competes with. The bot requires
 * the user to pick a profile in the join dialog, so joining always happens with a profile.
 */
class SkillEventJoinModel(
    var userId: Long? = null,
    var profileId: UUID? = null
) : CreationModel {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventJoinModel::class.java).toJson(this)
    }
}
