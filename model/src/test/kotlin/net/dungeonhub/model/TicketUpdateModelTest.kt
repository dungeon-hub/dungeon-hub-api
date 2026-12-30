package net.dungeonhub.model

import net.dungeonhub.enums.TicketParticipantRole
import net.dungeonhub.model.ticket.TicketParticipantUpdateModel
import net.dungeonhub.model.ticket.TicketUpdateModel
import net.dungeonhub.service.MoshiService
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TicketUpdateModelTest {
    @Test
    fun testParticipantsSerialization() {
        val model = TicketUpdateModel(
            null, null, null,
            listOf(TicketParticipantUpdateModel(5, TicketParticipantRole.AdditionalClaimer)),
            listOf(7)
        )

        val parsed = MoshiService.moshi.adapter(TicketUpdateModel::class.java).fromJson(model.toJson())!!

        assertEquals(model.addParticipants, parsed.addParticipants)
        assertEquals(listOf(7L), parsed.removeParticipants)
        assertNull(parsed.claimer)
    }
}
