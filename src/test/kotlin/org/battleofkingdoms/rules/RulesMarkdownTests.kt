package org.battleofkingdoms.rules

import org.battleofkingdoms.approval.verifyApproved
import org.battleofkingdoms.game.GameConfig
import org.junit.jupiter.api.Test
import java.nio.file.Path
import kotlin.test.assertEquals

class RulesMarkdownTests {
    @Test
    fun `RULES md matches the rules generated from the default settings`() {
        val preamble = "<!-- Generated from the game's default settings by RulesMarkdownTests. Don't edit by hand: " +
            "change the rules in src/main/kotlin/org/battleofkingdoms/rules/Rules.kt, run the tests and `mise run accept`. -->"
        verifyApproved(toMarkdown(rules(GameConfig()), preamble), Path.of("docs/rules/RULES.md"))
    }

    @Test
    fun `renders headings, bold, lists and tables`() {
        val document = RulesDocument(
            "Title",
            listOf(
                section("s") {
                    h2("Two")
                    p(Span.Text("Plain "), Span.Bold("bold"))
                    ul("one", "two")
                    table(listOf("A", "B"), listOf(listOf("+1", "—")))
                },
            ),
        )

        assertEquals(
            """
            # Title

            ## Two

            Plain **bold**

            - one
            - two

            | A | B |
            | --- | --- |
            | +1 | — |

            """.trimIndent(),
            toMarkdown(document),
        )
    }

    @Test
    fun `escapes markup characters in text and pipes in table cells`() {
        val document = RulesDocument("a_b", listOf(section("s") { table(listOf("x|y"), listOf(listOf("*z*"))) }))

        assertEquals("# a\\_b\n\n| x\\|y |\n| --- |\n| \\*z\\* |\n", toMarkdown(document))
    }
}
