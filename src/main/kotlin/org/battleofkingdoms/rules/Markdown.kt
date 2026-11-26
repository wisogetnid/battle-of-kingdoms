package org.battleofkingdoms.rules

/** Renders [document] as GitHub-flavoured Markdown, ending in a single newline. */
fun toMarkdown(document: RulesDocument, preamble: String? = null): String {
    val parts = buildList {
        preamble?.let { add(it) }
        add("# ${escape(document.title)}")
        document.sections.flatMap { it.blocks }.forEach { add(render(it)) }
    }
    return parts.joinToString("\n\n", postfix = "\n")
}

private fun render(block: Block): String = when (block) {
    is Block.Heading -> "#".repeat(block.level) + " " + escape(block.text)
    is Block.Paragraph -> block.spans.joinToString("") {
        when (it) {
            is Span.Text -> escape(it.text)
            is Span.Bold -> "**${escape(it.text)}**"
        }
    }
    is Block.BulletList -> block.items.joinToString("\n") { "- ${escape(it)}" }
    is Block.Table -> buildList {
        add(row(block.header))
        add(row(block.header.map { "---" }))
        block.rows.forEach { add(row(it)) }
    }.joinToString("\n")
}

private fun row(cells: List<String>) = cells.joinToString(" | ", "| ", " |") { escape(it).replace("|", "\\|") }

/** Escapes the characters that would otherwise turn plain rules text into Markdown or HTML markup. */
private fun escape(text: String) = text.replace(Regex("""[\\`*_\[\]<]""")) { "\\" + it.value }
