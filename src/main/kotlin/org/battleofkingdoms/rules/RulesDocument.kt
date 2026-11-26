package org.battleofkingdoms.rules

/**
 * A small, format-neutral document: just enough structure to write the player rules once and
 * render them to both HTML (the `/rules` page) and Markdown (`docs/rules/RULES.md`).
 */
data class RulesDocument(val title: String, val sections: List<Section>)

/** One named part of the rules, e.g. "battle", so parts can be rendered or checked on their own. */
data class Section(val name: String, val blocks: List<Block>)

sealed interface Block {
    data class Heading(val level: Int, val text: String) : Block
    data class Paragraph(val spans: List<Span>) : Block
    data class BulletList(val items: List<String>) : Block
    data class Table(val header: List<String>, val rows: List<List<String>>) : Block
}

sealed interface Span {
    data class Text(val text: String) : Span
    data class Bold(val text: String) : Span
}

/** Collects the blocks of one [Section]. */
class SectionBuilder {
    private val blocks = mutableListOf<Block>()

    fun h2(text: String) { blocks += Block.Heading(2, text) }
    fun h3(text: String) { blocks += Block.Heading(3, text) }
    fun p(text: String) { blocks += Block.Paragraph(listOf(Span.Text(text))) }
    fun p(vararg spans: Span) { blocks += Block.Paragraph(spans.toList()) }
    fun ul(vararg items: String) { blocks += Block.BulletList(items.toList()) }
    fun table(header: List<String>, rows: List<List<String>>) { blocks += Block.Table(header, rows) }

    fun build(): List<Block> = blocks.toList()
}

fun section(name: String, build: SectionBuilder.() -> Unit) = Section(name, SectionBuilder().apply(build).build())
