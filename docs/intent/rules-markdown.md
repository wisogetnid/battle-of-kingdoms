# Intent: player rules online and as Markdown

Confirmed 2026-11-26.

- **Outcome:** `docs/rules/RULES.md`, which playtesters can read on GitHub, with the
  same content and numbers as the `/rules` page served by the game.
- **User:** players and playtesters who can't reach the server while it is not running,
  since it's hosted ad hoc over a free Pinggy tunnel.
- **Why now:** the rules exist only on the running server; when it's down, nobody can read them.
- **Source:** one rules structure, built from the default `GameConfig`, split into sections
  (Build-up, Battle, Bonuses, Prize, Tips). It is rendered twice: to HTML for `/rules` and to
  Markdown for `docs/rules/RULES.md`. The wording stays exactly as it is today. Never two hand-kept copies.
- **Freshness:** `docs/rules/RULES.md` is guarded by an approval test; see
  [approval-tests.md](approval-tests.md).
- **Success:** change a number in `GameConfig` → tests go red with a readable diff →
  `mise run accept` → `docs/rules/RULES.md` matches `/rules` again.
- **Out of scope:** rewording the rules; specs/core.md's developer-facing "Game Rules" section;
  docs for the HTTP API or simulator; generating the file as part of the build; CI.
