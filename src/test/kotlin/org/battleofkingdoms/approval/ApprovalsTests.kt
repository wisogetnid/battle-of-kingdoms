package org.battleofkingdoms.approval

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import org.opentest4j.AssertionFailedError
import java.nio.file.Path
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class ApprovalsTests {
    @TempDir
    lateinit var dir: Path

    @Test
    fun `the received file keeps the extension last`() {
        assertEquals(Path.of("docs/RULES.received.md"), receivedPath(Path.of("docs/RULES.md")))
        assertEquals(Path.of("a.b.received.txt"), receivedPath(Path.of("a.b.txt")))
        assertEquals(Path.of("LICENSE.received"), receivedPath(Path.of("LICENSE")))
    }

    @Test
    fun `matching output passes and clears a stale received file`() {
        val approved = dir.resolve("out.md").apply { writeText("same") }
        val received = receivedPath(approved).apply { writeText("old") }

        verifyApproved("same", approved)

        assertFalse(received.exists())
    }

    @Test
    fun `different output fails with a diff and writes the received file`() {
        val approved = dir.resolve("out.md").apply { writeText("old") }

        val failure = assertThrows<AssertionFailedError> { verifyApproved("new", approved) }

        assertEquals("old", failure.expected.value)
        assertEquals("new", failure.actual.value)
        assertEquals("new", receivedPath(approved).readText())
        assertEquals("old", approved.readText())
    }

    @Test
    fun `a missing approved file fails and writes the received file`() {
        val approved = dir.resolve("out.md")

        assertThrows<AssertionFailedError> { verifyApproved("new", approved) }

        assertEquals("new", receivedPath(approved).readText())
        assertFalse(approved.exists())
    }
}
