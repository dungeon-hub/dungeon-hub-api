package net.dungeonhub.connection

import io.ktor.client.request.parameter
import io.ktor.client.request.setBody
import io.ktor.http.HttpMethod
import net.dungeonhub.auth.AuthenticationProvider
import net.dungeonhub.client.AuthenticatedClient
import net.dungeonhub.enums.SkillEventStatus
import net.dungeonhub.model.skill_event.SkillEventCreationModel
import net.dungeonhub.model.skill_event.SkillEventJoinModel
import net.dungeonhub.model.skill_event.SkillEventModel
import net.dungeonhub.model.skill_event.SkillEventParticipantModel
import net.dungeonhub.model.skill_event.SkillEventParticipantUpdateModel
import net.dungeonhub.model.skill_event.SkillEventProfileSelectModel
import net.dungeonhub.model.skill_event.SkillEventUpdateModel
import net.dungeonhub.structure.AuthenticatedModuleConnection
import net.dungeonhub.structure.ClientlessConnection
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * Connection for the skill events of a Discord server.
 *
 * Events are created and managed through the dashboard. The bot announces events in a Discord
 * channel with join/leave buttons and captures the event results.
 *
 * @see <a href="https://github.com/dungeon-hub/dungeon-hub-server">dungeon-hub-server</a>
 */
class SkillEventConnection(private val server: Long, override val client: AuthenticatedClient) :
    AuthenticatedModuleConnection(client) {
    override val moduleApiPrefix: String = "server/$server/skill-event"

    suspend fun getById(id: Long): SkillEventModel? = dhApiRequest(id) {}

    suspend fun getAllEvents(status: SkillEventStatus? = null): List<SkillEventModel>? =
        dhApiRequest("all") {
            if (status != null) {
                parameter("status", status.name)
            }
        }

    suspend fun createEvent(creationModel: SkillEventCreationModel): SkillEventModel? = dhApiRequest {
        method = HttpMethod.Post
        setBody(creationModel)
    }

    suspend fun updateEvent(id: Long, updateModel: SkillEventUpdateModel): SkillEventModel? =
        dhApiRequest(id) {
            method = HttpMethod.Put
            setBody(updateModel)
        }

    suspend fun getParticipants(eventId: Long): List<SkillEventParticipantModel>? =
        dhApiRequest("$eventId/participants") {}

    /** Persists the captured XP values and the finalized result of a participant. Used by the bot. */
    suspend fun updateParticipant(
        eventId: Long,
        userId: Long,
        updateModel: SkillEventParticipantUpdateModel
    ): SkillEventParticipantModel? = dhApiRequest("$eventId/participants/$userId") {
        method = HttpMethod.Put
        setBody(updateModel)
    }

    /**
     * Joins a Discord user to the event. The bot sends the [joinModel] with the Discord user id
     * of the user that clicked the join button. Dashboard users don't send a [joinModel] - their
     * Discord id is resolved from the authentication token.
     */
    suspend fun joinEvent(eventId: Long, joinModel: SkillEventJoinModel? = null): SkillEventParticipantModel? =
        dhApiRequest("$eventId/join") {
            method = HttpMethod.Post
            if (joinModel != null) {
                setBody(joinModel)
            }
        }

    /**
     * Selects the SkyBlock profile of a participant. Only possible while the event is still
     * SCHEDULED. The bot calls this when a participant picks a profile in the management menu.
     */
    suspend fun selectProfile(eventId: Long, userId: Long, profileId: UUID): SkillEventParticipantModel? =
        dhApiRequest("$eventId/participants/$userId/profile") {
            method = HttpMethod.Put
            setBody(SkillEventProfileSelectModel(userId = userId, profileId = profileId))
        }

    /** Removes a Discord user from the event. Only possible before the event starts. */
    suspend fun leaveEvent(eventId: Long, joinModel: SkillEventJoinModel? = null): SkillEventParticipantModel? =
        dhApiRequest("$eventId/leave") {
            method = HttpMethod.Post
            if (joinModel != null) {
                setBody(joinModel)
            }
        }

    companion object {
        private val instances: MutableMap<Long, ClientlessSkillEventConnection> = ConcurrentHashMap()

        operator fun get(server: Long): ClientlessSkillEventConnection {
            return instances.computeIfAbsent(server) { ClientlessSkillEventConnection(it) }
        }

        class ClientlessSkillEventConnection(private val server: Long) : ClientlessConnection<SkillEventConnection> {
            override fun authenticated(authenticationProvider: AuthenticationProvider): SkillEventConnection {
                return SkillEventConnection(server, AuthenticatedClient(authenticationProvider))
            }
        }
    }
}
