Tool: Claude Sonnet 5.5
Date: 2026-11-25
Prompt: docs/ai/l3-prompt.txt

I wrote `spec.md` with the 10 testable requirements (REQ-1 to REQ-10), the 3 user stories with acceptance criteria, Gherkin scenarios for the first story, and the assumptions and concerns.

To fill the two open questions in the intent, I assumed an empty result (no error) when no movie has the chosen rating, and one rating at a time, with multi-select out of scope. The bigger concern is that exact-match filtering means a parent who picks PG never sees G movies. The intent should say whether "family-appropriate" includes lower ratings.

# Requirements Spec: Find family-appropriate movies quickly

Source: intent.md (draft). System: Rotten Potatoes movie catalog (Movie, Rating, MovieCatalog). Behaviour is verified through the domain classes; there is no web page yet.

## 1. Functional requirements

- REQ-1: The Rating type accepts exactly five values: G, PG, PG-13, R and NC-17. Any other value is rejected.
- REQ-2: Given a chosen rating, the catalog returns only movies whose rating equals the chosen rating.
- REQ-3: Given a chosen rating, the catalog returns every movie that has that rating (none is left out).
- REQ-4: The catalog returns the full list (no rating chosen) ordered with the newest movie first.
- REQ-5: Movies with the same release date keep a stable, deterministic order in the full list. (See assumption A3.)
- REQ-6: Choosing a rating does not change, add or remove any movie in the catalog; the full list is still available afterwards.
- REQ-7: When no movie has the chosen rating, the catalog returns an empty result and does not fail or throw an error. (See assumption A1.)
- REQ-8: The feature works without login and stores or requires no personal data.
- REQ-9: The feature is implemented in plain Java with no database; all data is held in memory.
- REQ-10: The feature can be exercised through the Movie, Rating and MovieCatalog classes without any user interface.

## 2. User stories

### Story 1: Filter by rating
As a parent of a young child,
So that I can quickly see which movies are suitable without opening each one,
I want to pick one rating and see only the movies with that rating.

Acceptance criteria:
- AC-1.1: After I pick a rating, every movie shown has that rating.
- AC-1.2: No movie with the chosen rating is missing from the result.
- AC-1.3: I can pick only one of G, PG, PG-13, R or NC-17.
- AC-1.4: If no movie has that rating, I get an empty result, not an error.

### Story 2: Newest first
As a parent browsing the full list,
So that I find recent movies without scrolling to the end,
I want the newest movies to appear first.

Acceptance criteria:
- AC-2.1: In the full list, each movie is released on or after the movie that follows it.
- AC-2.2: Movies with the same release date always appear in the same order.
- AC-2.3: Showing the list newest-first does not remove or change any movie.

### Story 3: Private use
As a parent,
So that I can use the catalog without sharing anything about myself or my child,
I want to filter and browse without logging in or giving personal data.

Acceptance criteria:
- AC-3.1: Filtering and browsing work with no login step.
- AC-3.2: No personal data is requested, used or stored by the feature.

## 3. Gherkin scenarios for Story 1

```gherkin
Feature: Filter movies by rating

  Background:
    Given a catalog with these movies:
      | title      | rating |
      | Toy Tale   | G      |
      | Space Pup  | G      |
      | Hero Squad | PG-13  |
      | Night Hunt | R      |

  Scenario: Happy path - one rating with several matches
    When the parent picks the rating "G"
    Then the result contains "Toy Tale" and "Space Pup"
    And the result contains no other movie

  Scenario: Happy path - one rating with a single match
    When the parent picks the rating "R"
    Then the result contains only "Night Hunt"

  Scenario: Sad path - no movie has the chosen rating
    When the parent picks the rating "NC-17"
    Then the result is empty
    And no error occurs

  Scenario: Sad path - rating outside the allowed five
    When the parent picks the rating "PG-18"
    Then the choice is rejected
    And the catalog is unchanged

  Scenario: Sad path - empty catalog
    Given an empty catalog
    When the parent picks the rating "G"
    Then the result is empty
    And no error occurs
```

## 4. Assumptions and areas of concern

### Assumptions (not stated in the intent)
- A1: The intent leaves open what the parent sees when no movie matches. Assumed: an empty result with no error. A friendly message belongs to the future UI and is out of scope.
- A2: The intent leaves open multi-select. Assumed: out of scope; exactly one rating at a time.
- A3: "Newest" means latest release date (or release year if no full date exists in Movie). Ties are broken by title, alphabetically, for a stable order.
- A4: The L2 Movie class has a rating and a release date/year; Rating is or can be an enumeration of the five values. If not, that is a prerequisite change.
- A5: Rating matching is exact. Choosing PG does not include G, and choosing PG-13 does not include PG.
- A6: Newest-first applies to the full (unfiltered) list. Whether a filtered list is also newest-first is not stated; assumed yes, since it is harmless and consistent.
- A7: Every movie in the catalog has exactly one rating.
- A8: Verification is by automated checks against the domain classes, run in plain Java.
- A9: Rejecting an invalid rating is possible only if the rating input is not already restricted by the type system.

### Areas of concern
- C1: The primary persona is a parent of an 8-year-old, but exact-match filtering means choosing PG shows no G movies. The parent may miss suitable films. The intent does not say whether "family-appropriate" should include lower ratings.
- C2: The title says "family-appropriate", but the outcome only filters by rating. Ratings are an imperfect proxy for suitability, and unrated or re-rated movies are not covered.
- C3: Movies with a missing or unknown rating or release date are not addressed (data quality in the L2 catalog).
- C4: The intent says "every moviegoer" as secondary users, but all stories target parents. Needs of other users are not specified.
- C5: "Takes too long" is not measured. No performance target is given, so none is specified here. With an in-memory catalog this is unlikely to matter, but the success measure is undefined.
- C6: The user-facing behaviour (how the choice is made, how results are displayed) cannot be checked until a web page exists. Acceptance here is through the domain classes only.
- C7: The intent is a draft, and it was written for a customer proxy rather than the parent directly. The assumptions above should be confirmed with the customer.
