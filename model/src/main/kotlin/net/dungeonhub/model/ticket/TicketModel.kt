package net.dungeonhub.model.ticket

import net.dungeonhub.enums.TicketParticipantRole
import net.dungeonhub.enums.TicketState
import net.dungeonhub.model.discord_channel.DiscordChannelModel
import net.dungeonhub.model.discord_user.DiscordUserModel
import net.dungeonhub.model.ticket_panel.TicketPanelModel
import net.dungeonhub.structure.model.UpdateableModel
import java.time.Instant

class TicketModel(
    val id: Long,
    val state: TicketState,
    val channel: DiscordChannelModel?,
    val ticketPanel: TicketPanelModel,
    val user: DiscordUserModel,
    val claimer: DiscordUserModel?,
    val created: Instant,
    val formResponses: List<TicketFormResponseModel>,
    val participants: List<TicketParticipantModel> = emptyList()
): UpdateableModel<TicketUpdateModel, TicketModel> {
    override fun getUpdateModel(): TicketUpdateModel {
        return TicketUpdateModel(null, null, null, null, null)
    }

    /**
     * All users that have the given role in this ticket.
     */
    fun participants(role: TicketParticipantRole): List<DiscordUserModel> = participants.filter { it.role == role }.map { it.user }

    fun hasParticipant(userId: Long, role: TicketParticipantRole? = null): Boolean =
        participants.any { it.user.id == userId && (role == null || it.role == role) }
}
