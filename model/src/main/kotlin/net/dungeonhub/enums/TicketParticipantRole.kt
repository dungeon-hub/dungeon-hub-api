package net.dungeonhub.enums

/**
 * The role a user has in a ticket in addition to being its creator or claimer.
 * Each role maps to a [TicketPermissionCandidate], which decides the permissions the participant gets.
 * The server stores the ordinal, so existing entries must not be reordered or removed and new entries go at the end.
 */
enum class TicketParticipantRole(val permissionCandidate: TicketPermissionCandidate) {
    /**
     * Helps handling the ticket and gets the same permissions as the claimer.
     */
    AdditionalClaimer(TicketPermissionCandidate.TicketClaimer),

    /**
     * Is only invited into the ticket, e.g. by its creator, and gets the permissions of [TicketPermissionCandidate.TicketGuest].
     */
    Guest(TicketPermissionCandidate.TicketGuest)
}
