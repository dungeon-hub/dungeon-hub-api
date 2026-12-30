package net.dungeonhub.model.ticket

import net.dungeonhub.enums.TicketParticipantRole

/**
 * Adds a user to a ticket with the given role, or changes the role if the user is already a participant.
 */
data class TicketParticipantUpdateModel(
    val user: Long,
    val role: TicketParticipantRole
)
