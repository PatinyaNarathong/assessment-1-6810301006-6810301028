# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-22 | PatinyaNarathong and Houngsakoun | none for the draft (instructor sample draft); Claude for guidance | Draft: findByRating and 2 tests; Claude: step-by-step explanation, code check, byRating Javadoc formatting, wording of docs/A1.md | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | Rejected the sort, the null branch, the mutable list and 1 test; kept the @see idea and 1 test |