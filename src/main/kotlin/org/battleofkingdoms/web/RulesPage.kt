package org.battleofkingdoms.web

import kotlinx.html.FlowContent
import kotlinx.html.HTML
import kotlinx.html.a
import kotlinx.html.b
import kotlinx.html.body
import kotlinx.html.h1
import kotlinx.html.h2
import kotlinx.html.h3
import kotlinx.html.head
import kotlinx.html.li
import kotlinx.html.p
import kotlinx.html.table
import kotlinx.html.td
import kotlinx.html.th
import kotlinx.html.title
import kotlinx.html.tr
import kotlinx.html.ul
import org.battleofkingdoms.game.GameConfig
import org.battleofkingdoms.rules.Block
import org.battleofkingdoms.rules.Span
import org.battleofkingdoms.rules.rules

const val RULES_PATH = "/rules"

/** The rules for players, rendered from [rules] with numbers from [config], so the page matches the game. */
fun HTML.rulesPage(config: GameConfig) {
    val document = rules(config)
    head { title("Rules – Battle of Kingdoms") }
    body {
        h1 { +document.title }
        p { a(href = "/") { +"Home" } }
        document.sections.flatMap { it.blocks }.forEach { block(it) }
    }
}

private fun FlowContent.block(block: Block) {
    when (block) {
        is Block.Heading -> when (block.level) {
            2 -> h2 { +block.text }
            3 -> h3 { +block.text }
            else -> error("Unsupported heading level ${block.level}")
        }
        is Block.Paragraph -> p {
            block.spans.forEach {
                when (it) {
                    is Span.Text -> +it.text
                    is Span.Bold -> b { +it.text }
                }
            }
        }
        is Block.BulletList -> ul { block.items.forEach { li { +it } } }
        is Block.Table -> table {
            tr { block.header.forEach { th { +it } } }
            block.rows.forEach { row -> tr { row.forEach { td { +it } } } }
        }
    }
}
