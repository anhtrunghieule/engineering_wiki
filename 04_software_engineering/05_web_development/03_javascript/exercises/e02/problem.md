# Print a luggage label

[All exercises](../README.md) · [Study notes](../../02_strings_operators.md)

You work at an airport check-in desk. Print a destination code, calculate the baggage fee, and check whether the bag qualifies for express handling.

## 1. Create a destination code

```javascript
const city = "  Helsinki  ";
```

1. Use `trim()` to save the city name without the spaces at either end. Keep the original `city` for comparison.
2. Take the first three characters of the trimmed name and convert them to uppercase.
3. Print the code and the length of the **full trimmed name**.
4. Repeat with `" oslo "`.

| Original text | Trimmed name | Code | Length |
| --- | --- | --- | ---: |
| `"  Helsinki  "` | Helsinki | `HEL` | 8 |
| `" oslo "` | oslo | `OSL` | 4 |

## 2. Print a baggage label

The first 20 kg are free. Each whole kilogram above 20 kg costs €6.

1. Use a comparison and a ternary expression to choose between an extra fee and zero.
2. Use a template literal to combine `HEL`, the weight, and the fee.
3. Run your code once for each weight below.

**Example.** A 23 kg bag is 3 kg over the limit. The fee is 3 × €6 = €18.

| Weight | Expected label |
| ---: | --- |
| 18 | `HEL - 18 kg - €0` |
| 20 | `HEL - 20 kg - €0` |
| 23 | `HEL - 23 kg - €18` |

## 3. Check express handling

Write **one Boolean expression** that answers both questions.

- Does the bag weigh 20 kg or less?
- Does the passenger have a priority pass, a premium ticket, or both?

Both answers must be yes for express handling. Use `||` to group the two passenger options and `&&` to include the weight check.

**Try each row separately.** The first three columns are inputs. Print the result shown in the last column.

| Weight | Pass | Premium | Express |
| ---: | --- | --- | --- |
| 20 | false | true | true |
| 21 | true | true | false |
| 12 | false | false | false |
