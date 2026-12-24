package net.dungeonhub.model.skill_event

import net.dungeonhub.service.MoshiService
import net.dungeonhub.structure.model.CreationModel

/**
 * Identifies the Discord user that joins or leaves a skill event.
 *
 * The bot sends this when a user clicks the join/leave button of an event announcement.
 * Dashboard users don't send it - their Discord id is resolved from the authentication token.
 */
class SkillEventJoinModel(
    var userId: Long? = null
) : CreationModel {
    fun toJson(): String {
        return MoshiService.moshi.adapter(SkillEventJoinModel::class.java).toJson(this)
    }
}
