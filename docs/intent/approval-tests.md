# Intent: approval tests for generated files

Confirmed 2026-11-26.

- **Outcome:** a way to keep generated, committed files in sync with the code, where every
  change to them shows up as a diff a human reviews and accepts.
- **Concept:** a test renders the output and compares it with the committed approved file.
  If they differ, or the approved file is missing, it writes `X.received.ext` next to
  `X.ext` and fails. The approved file keeps its clean name (e.g. `docs/rules/RULES.md`), so readers
  never see "approved" in it.
- **Accepting:** `mise run accept` turns every pending `X.received.ext` into `X.ext` and
  removes the received files. It works on any number of files, not just one.
- **Helper:** a small hand-rolled helper in the test sources (compare, write `.received`,
  fail with a hint to run `mise run accept`). No ApprovalTests library.
- **Hygiene:** `*.received.*` is gitignored.
- **Used for now:** `docs/rules/RULES.md`, the player rules; see [rules-markdown.md](rules-markdown.md).
- **Also used for:** the JSON player views of one seeded game through every phase
  (`src/test/approved/player-views.json`), guarding the API contract and hidden information.
- **Later (not now):** one approval test per rules section, possibly split into one file per
  section; deciding which other outputs (e.g. simulator reports, battle logs) are worth an
  approval test.
