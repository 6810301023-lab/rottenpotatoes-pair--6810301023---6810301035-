Tool: Claude (drafted in the same chat as the lab questions, not a fresh chat)
Prompt: docs/ai/l4-prompt.txt (worksheet block 2.2)

## 1. Test cases
| id | method | input | expected result | covers |
|---|---|---|---|---|
| TC-01 | requiresRating | 1950-06-15 | false | RP1, typical before-start date |
| TC-02 | requiresRating | 1968-10-31 | false | RP1, BV: last day before start |
| TC-03 | requiresRating | 1968-11-01 | true | RP2, BV: start day |
| TC-04 | requiresRating | 1997-12-20 | true | RP2, typical after-start date |
| TC-05 | requiresRating | null | NullPointerException | RP3, null date |
| TC-06 | isAllowed | 1950-06-15, null | true | DP1 x RT1 |
| TC-07 | isAllowed | 1968-10-31, null | true | BV before start x RT1 |
| TC-08 | isAllowed | 1968-11-01, G | true | BV on start x RT2 |
| TC-09 | isAllowed | 1997-12-20, PG | true | DP2 x RT2 |
| TC-10 | isAllowed | null, null | NullPointerException | DP3 x RT1 |
| TC-11 | isAllowed | null, G | NullPointerException | DP3 x RT2 |

## 2. Partitions and boundary values
- DP (releaseDate): DP1 before 1968-11-01; DP2 on or after 1968-11-01; DP3 null
- RT (rating): RT1 null (no rating); RT2 present
- BV: 1968-10-31 and 1968-11-01

## 3. Undecided cases and assumptions
- isAllowed(1968-11-01, null): @return does not say when the result is false
- isAllowed(1997-12-20, null): same reason
- Assumed every Rating value behaves the same, so one value (G or PG) represents RT2
- The 1930 release-year rule belongs to Movie and is not tested here