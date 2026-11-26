package org.battleofkingdoms.server

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import io.ktor.http.HttpStatusCode
import org.battleofkingdoms.approval.verifyApproved
import org.junit.jupiter.api.Test
import java.nio.file.Path
import kotlin.test.assertEquals

/**
 * The player view is the API contract and decides what each player may see. This snapshot plays one seeded
 * game through every phase and approves the JSON, so any change to its shape or to hidden information
 * shows up as a reviewed diff.
 */
class PlayerViewApprovalTests {

    @Test
    fun `player views through a seeded game`() = apiTest { api ->
        val gameId = api.createGame(players = 3, host = "anna")
        val snapshots = linkedMapOf<String, JsonNode>()

        snapshots["0. waiting for players (anna)"] = api.view(gameId, "anna")

        api.join(gameId, "ben")
        api.join(gameId, "cleo")
        snapshots["1. build-up, turn 1 (anna)"] = api.view(gameId, "anna")

        val upgrade = api.view(gameId, "anna")["affordableUpgrades"].first().asText()
        ok(api.post("/games/$gameId/players/anna/upgrades", mapOf("into" to upgrade)))
        listOf("anna", "ben", "cleo").forEach { ok(api.post("/games/$gameId/players/$it/ready")) }
        snapshots["2. battle, before committing (anna)"] = api.view(gameId, "anna")

        ok(api.post("/games/$gameId/players/anna/army", mapOf(upgrade to 1)))
        ok(api.post("/games/$gameId/players/ben/army", mapOf("HORDE" to 1)))
        ok(api.post("/games/$gameId/players/cleo/army", emptyMap<String, Int>()))
        snapshots["3. claim, the winner sees the drawn artifact (anna)"] = api.view(gameId, "anna")
        snapshots["4. claim, a loser doesn't (ben)"] = api.view(gameId, "ben")

        ok(api.post("/games/$gameId/players/anna/claim", mapOf("take" to "ARTIFACT")))
        snapshots["5. build-up, turn 2 (anna)"] = api.view(gameId, "anna")
        snapshots["6. build-up, turn 2, anna's artifact is public (ben)"] = api.view(gameId, "ben")

        val json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(snapshots).replace(gameId, "<gameId>")
        verifyApproved("$json\n", Path.of("src/test/approved/player-views.json"))
    }

    private suspend fun ok(response: io.ktor.client.statement.HttpResponse) =
        assertEquals(HttpStatusCode.OK, response.status, TestApi.json(response).toString())

    private companion object {
        val mapper = jacksonObjectMapper()
    }
}
