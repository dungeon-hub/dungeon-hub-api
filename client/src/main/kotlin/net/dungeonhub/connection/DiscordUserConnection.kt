package net.dungeonhub.connection

import io.ktor.client.request.parameter
import io.ktor.client.request.setBody
import io.ktor.http.HttpMethod
import net.dungeonhub.auth.AuthenticationProvider
import net.dungeonhub.client.AuthenticatedClient
import net.dungeonhub.client.DungeonHubClient
import net.dungeonhub.model.carry.CarryCountsModel
import net.dungeonhub.model.discord_user.DiscordUserModel
import net.dungeonhub.model.discord_user.DiscordUserUpdateModel
import net.dungeonhub.model.ticket.TicketModel
import net.dungeonhub.structure.AuthenticatedModuleConnection
import net.dungeonhub.structure.ClientlessConnection
import java.util.*

class DiscordUserConnection(override val client: DungeonHubClient) : AuthenticatedModuleConnection(client) {
    override val moduleApiPrefix = "discord-users"

    suspend fun getById(id: Long): DiscordUserModel? = dhApiRequest(id) {}

    suspend fun getByIdOrCreate(id: Long) : DiscordUserModel? {
        return getById(id) ?: updateUser(id, DiscordUserUpdateModel(null, null))
    }

    suspend fun getLinkedById(id: Long): DiscordUserModel? {
        return getById(id)?.takeIf { discordUserModel -> discordUserModel.minecraftId != null }
    }

    suspend fun getAll(): List<DiscordUserModel>? = dhApiRequest("all") {}

    suspend fun updateUser(id: Long, updateModel: DiscordUserUpdateModel): DiscordUserModel? = dhApiRequest(id) {
        method = HttpMethod.Put
        setBody(updateModel)
    }

    suspend fun getCarryCount(id: Long, guildId: Long): Int? = dhApiRequest("$id/carries/$guildId") {}

    suspend fun getCarryCounts(id: Long, guildId: Long): CarryCountsModel? = dhApiRequest("$id/carries/$guildId/summary") {}

    suspend fun findUserByUuid(uuid: UUID): DiscordUserModel? = dhApiRequest("find") {
        parameter("uuid", uuid)
    }

    suspend fun getMyClaimedTickets(): List<TicketModel>? = dhApiRequest("me/claimed-tickets") {}

    /** Tickets the current user was added to as a participant, e.g. as an additional claimer. */
    suspend fun getMyParticipatingTickets(): List<TicketModel>? = dhApiRequest("me/participating-tickets") {}

    companion object : ClientlessConnection<DiscordUserConnection> {
        override fun authenticated(authenticationProvider: AuthenticationProvider): DiscordUserConnection {
            return DiscordUserConnection(AuthenticatedClient(authenticationProvider))
        }
    }
}