---
name: approval-tests
description: Use approval tests (verifyApproved + `mise run accept`) whenever code produces a text-based artifact whose exact content matters — generated Markdown/docs, HTML pages, JSON responses or DTOs, config files, reports, logs. Use when adding or changing such output, or when a test would otherwise assert on a long string or many fields of one text output.
---

# Approval tests in Battle of Kingdoms

An approval test renders an output and compares it with a committed file. A reviewed diff replaces a
hand-written assertion, so every change to the output is seen and accepted on purpose.
Background and decisions: `docs/intent/approval-tests.md`.

## When to reach for one

Use an approval test when the output is **text** and its **whole content** matters:

- Generated docs: `docs/rules/RULES.md` (the first one), any future per-section rules files
- JSON: API responses / player-view DTOs for a seeded game, config or data files the code writes
- HTML pages rendered by `web/` for a fixed game state
- Human-readable reports and logs: battle logs, simulator reports for a fixed seed

Don't use one for a single value or rule (use a plain `assertEquals`), for output that isn't
deterministic, or as a substitute for a focused unit test of a rule — approve the shape, test the rule.

## How

```kotlin
import org.battleofkingdoms.approval.verifyApproved

verifyApproved(actual = render(...), approved = Path.of("src/test/approved/player-view.json"))
```

- **Helper:** `src/test/kotlin/org/battleofkingdoms/approval/Approvals.kt`. On a mismatch, or when the
  approved file is missing, it writes `X.received.ext` next to `X.ext` and fails with a diff and the hint
  to run `mise run accept`. Paths are relative to the project directory.
- **Where the approved file lives:**
  - Files people read (docs like `docs/rules/RULES.md`): at their real location, with their real name.
  - Test-only snapshots (JSON, HTML, logs): under `src/test/approved/`, named after what they show.
- **Register the approved file as a test input** in `build.gradle.kts` (`tasks.test { inputs.files(...) }`),
  or Gradle skips the tests as up to date when only the approved file changed. Add `src/test/approved`
  once as a directory input when the first snapshot goes there.
- **Make the output deterministic first:** fixed seeds (`GameConfig`, `Game.create(..., seed)`), stable
  ordering (sort maps and sets), no timestamps, random UUIDs or absolute paths. Pretty-print JSON with
  sorted keys so diffs are readable.
- **First run** always fails (no approved file yet). Read the `.received` file properly before accepting:
  it becomes the specification.

## Workflow

1. Write the test with `verifyApproved`, run `mise run test`.
2. Review every `*.received.*` file (or the diff against the approved one).
3. `mise run accept` turns each `X.received.ext` into `X.ext` (`*.received*` is gitignored).
4. Run the tests again: green. Commit the approved file together with the code change that caused it.

Never accept a received file without reading the diff, and never edit an approved file by hand to make
a test pass — change the code that generates it.
