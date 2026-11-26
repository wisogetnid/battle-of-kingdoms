package org.battleofkingdoms.approval

import org.opentest4j.AssertionFailedError
import java.nio.file.Path
import kotlin.io.path.deleteIfExists
import kotlin.io.path.exists
import kotlin.io.path.name
import kotlin.io.path.readText
import kotlin.io.path.writeText

/**
 * Approval testing: [actual] must equal the committed [approved] file. Otherwise the output is written
 * next to it as `X.received.ext` and the test fails with a diff; review it and run `mise run accept`
 * to turn every received file into its approved one. Paths are relative to the project directory.
 */
fun verifyApproved(actual: String, approved: Path) {
    val received = receivedPath(approved)
    val expected = if (approved.exists()) approved.readText() else null
    if (actual == expected) {
        received.deleteIfExists()
        return
    }
    received.writeText(actual)
    val problem = if (expected == null) "$approved doesn't exist yet" else "$approved differs from the generated output"
    throw AssertionFailedError(
        "$problem. Review $received, then run `mise run accept` to approve it.",
        expected.orEmpty(),
        actual,
    )
}

/** `RULES.md` → `RULES.received.md`; a file without an extension just gets `.received` appended. */
fun receivedPath(approved: Path): Path {
    val name = approved.name
    val dot = name.lastIndexOf('.')
    val received = if (dot > 0) name.substring(0, dot) + ".received" + name.substring(dot) else "$name.received"
    return approved.resolveSibling(received)
}
