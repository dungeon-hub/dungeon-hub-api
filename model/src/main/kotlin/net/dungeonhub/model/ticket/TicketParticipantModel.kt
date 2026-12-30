package net.dungeonhub.model.ticket

import net.dungeonhub.enums.TicketParticipantRole
import net.dungeonhub.model.discord_user.DiscordUserModel

/**
 * A user that was added to a ticket, next to its creator and claimer.
 */
data class TicketParticipantModel(
    val user: DiscordUserModel,
    val role: TicketParticipantRole
)
