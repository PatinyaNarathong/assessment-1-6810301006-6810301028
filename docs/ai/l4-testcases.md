Tool: Claude Sonnet 5.5
Date: 2026-12-08
Prompt: docs/ai/l4-prompt.txt

## 1. Test cases

All dates are ISO dates (yyyy-mm-dd). "NPE" means a `NullPointerException` is thrown.

### `requiresRating(LocalDate releaseDate)`

| id | method | input | expected result | covers |
|---|---|---|---|---|
| R1 | requiresRating | null | NPE | Invalid partition: null date |
| R2 | requiresRating | 1968-10-31 | false | Boundary: last day before MPAA_START |
| R3 | requiresRating | 1968-11-01 | true | Boundary: exactly MPAA_START (the "on" point) |
| R4 | requiresRating | 1968-11-02 | true | Boundary: first day after MPAA_START |
| R5 | requiresRating | 1950-06-15 | false | Partition: typical date before MPAA_START |
| R6 | requiresRating | 1920-01-01 | false | Partition: before MPAA_START and before 1930 (the 1930 rule is not applied here) |
| R7 | requiresRating | 1995-07-04 | true | Partition: typical date after MPAA_START |
| R8 | requiresRating | 1969-01-01 | true | Partition: after MPAA_START, in a later year with an earlier month and day |
| R9 | requiresRating | 2100-01-01 | true | Partition: far-future date (no upper limit stated) |
| R10 | requiresRating | `MPAA_START` | true | Boundary: the constant itself |
| R11 | requiresRating | LocalDate.MIN | false | Extreme low value (see assumption A-6) |
| R12 | requiresRating | LocalDate.MAX | true | Extreme high value (see assumption A-6) |
| R13 | (constant) | read `MPAA_START` | equals 1968-11-01 | The constant is part of the contract |

### `isAllowed(LocalDate releaseDate, Rating rating)`

| id | method | input (date, rating) | expected result | covers |
|---|---|---|---|---|
| A1 | isAllowed | null, null | NPE | Invalid partition: null date, rating null |
| A2 | isAllowed | null, PG | NPE | Invalid partition: null date, rating present |
| A3 | isAllowed | 1968-10-31, null | true | Boundary: last day before, unrated |
| A4 | isAllowed | 1968-11-01, null | false | Boundary: exactly MPAA_START, unrated |
| A5 | isAllowed | 1968-11-02, null | false | Boundary: first day after, unrated |
| A6 | isAllowed | 1968-10-31, R | true | Boundary: last day before, rated |
| A7 | isAllowed | 1968-11-01, R | true | Boundary: exactly MPAA_START, rated |
| A8 | isAllowed | 1950-06-15, null | true | Partition: before, unrated |
| A9 | isAllowed | 1950-06-15, G | true | Partition: before, rated |
| A10 | isAllowed | 1995-07-04, null | false | Partition: on or after, unrated |
| A11 | isAllowed | 1995-07-04, G | true | Partition: on or after, rated (G) |
| A12 | isAllowed | 1995-07-04, PG | true | Same partition, enum value PG |
| A13 | isAllowed | 1995-07-04, PG-13 | true | Same partition, enum value PG-13 |
| A14 | isAllowed | 1995-07-04, R | true | Same partition, enum value R |
| A15 | isAllowed | 1995-07-04, NC-17 | true | Same partition, enum value NC-17 |
| A16 | isAllowed | 1920-01-01, null | true | Before MPAA_START and before 1930: this method does not apply the 1930 rule |
| A17 | isAllowed | 2100-01-01, null | false | Far-future date, unrated |
| A18 | isAllowed | `MPAA_START`, null | false | Boundary via the constant |
| A19 | isAllowed | 1969-01-01, null | false | After, in a later year with an earlier month and day, unrated |
| A20 | both | for every date used above, with rating null | `isAllowed(d, null)` equals `!requiresRating(d)` | Consistency between the two methods, derived from the contract |

## 2. Partitions and boundary values used

**`requiresRating`**
- Partitions on `releaseDate`:
  - null (invalid, throws NPE)
  - before 1968-11-01 (false)
  - on or after 1968-11-01 (true)
- Boundary values, on the single boundary at 1968-11-01:
  - 1968-10-31 (off point)
  - 1968-11-01 (on point)
  - 1968-11-02 (first value inside the upper partition)
- Extra points: dates in different years, months and days than the boundary, so that a comparison on one field only would fail (R8). Also the far past and far future (R6, R9, R11, R12).

**`isAllowed`**
- Partitions on `releaseDate`: null, before 1968-11-01, on or after 1968-11-01.
- Partitions on `rating`: null, non-null. Non-null splits into the five enum values. The contract treats them all alike ("has a rating"), so they form one partition, but I test every value because the enum is tiny.
- Combination partitions (date × rating), which are the actual decision table:
  - null date, any rating: NPE (A1, A2)
  - before, null rating: true (A3, A8, A16)
  - before, rated: true (A6, A9)
  - on or after, null rating: false (A4, A5, A10, A17–A19)
  - on or after, rated: true (A7, A11–A15)
- Boundary values: the same three dates as above (1968-10-31, 1968-11-01, 1968-11-02), each crossed with null and non-null rating where it changes the outcome. The pair (1968-11-01, R) is true and (1968-11-01, null) is false, which shows that the rating alone decides at the boundary.

## 3. What the contract does not decide, and my assumptions

**Not decided by the contract**
1. **`isAllowed` returns false in which cases.** The Javadoc says only "true if the movie has a rating or was released before…". It never says "false otherwise", unlike `requiresRating`. The class description ("a rating is required for every movie released on or after…") strongly implies false for an unrated movie on or after the date, but the `@return` text alone does not say it.
2. **Exception details.** The contract names `NullPointerException` but gives no message. I assume the exact type or a subclass, and no particular message.
3. **Which null is reported when both arguments are null.** The contract says only that a null `releaseDate` throws NPE. A null rating is valid, so there is no conflict, but the contract does not spell out the combined case.
4. **Extreme dates.** The contract does not say whether `LocalDate.MIN` and `LocalDate.MAX` are supported, or whether other extreme or unusual dates (for example far before 1582) are treated differently.
5. **Rating values beyond the five.** If the enum gains values later, the contract does not say whether they count as "a rating". It also does not say anything about any special "unrated" constant, since unrated is represented only by null.
6. **Interaction with the 1930 rule.** The contract says that rule belongs to `Movie`, so I conclude these methods ignore it (R6, A16). It does not say what a caller should expect for a pre-1930 date, only that this class does not handle it.
7. **Time zones, calendar systems and time of day.** `LocalDate` carries none of these, so I treat them as out of scope.
8. **Thread safety and repeatability.** The contract says "pure functions" and "no state". I do not test concurrency, but I assume repeated calls with the same arguments give the same result.

**Assumptions I made**
- **A-1.** `isAllowed` returns false when the rating is null and the date is on or after 1968-11-01 (point 1 above).
- **A-2.** A rated movie released before 1968-11-01 is allowed (true). This follows from "or" in the contract, so it is a reading rather than a gap, but I name it because A6 and A9 depend on it.
- **A-3.** `MPAA_START` is the date stated in the contract (1968-11-01), which is why R13 is included.
- **A-4.** All five enum values are equivalent for these methods, so one value would be enough. Testing all five is cheap insurance, not a requirement.
- **A-5.** The consistency property A20 follows from the two Javadocs and from A-1.
- **A-6.** `LocalDate.MIN` and `LocalDate.MAX` are valid inputs and behave as the "on or after" rule implies (false and true). If an implementation rejects them, R11 and R12 should be dropped, not treated as a contract violation.