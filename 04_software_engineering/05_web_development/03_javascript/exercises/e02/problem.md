# Print a luggage label

[All exercises](../README.md) · [Study notes](../../02_strings_operators.md)

## 1. Clean the destination

Given `const city = "  Helsinki  "`, trim the whitespace, take the first three characters, and convert them to uppercase. Log the code and the length of the trimmed name. Keep the original value for comparison.

**Expected output** is `HEL` and `8`. Repeat with `" oslo "` to get `OSL` and `4`.

## 2. Calculate the baggage fee

A passenger pays €6 per whole kilogram above a 20 kg allowance. Use a comparison and a ternary expression to calculate the fee. Use a template literal to produce a label.

| Weight | Expected label |
| ---: | --- |
| 18 | `HEL - 18 kg - €0` |
| 20 | `HEL - 20 kg - €0` |
| 23 | `HEL - 23 kg - €18` |

## 3. Check eligibility

Express the rule as one Boolean expression. A bag qualifies for express handling if it weighs at most 20 kg and the passenger has either a priority pass or a premium ticket. Test all three cases.

| Weight | Pass | Premium | Express |
| ---: | --- | --- | --- |
| 20 | false | true | true |
| 21 | true | true | false |
| 12 | false | false | false |
