# Inspect a delivery route

[All exercises](../README.md) · [Study notes](../../03_conditional_loop_statement.md)

Each number in the route tells you how many parcels are waiting at one stop. Read the route from left to right.

```javascript
const route = [0, 3, 5, 6, 10];
```

## 1. Describe every stop

Use `for...of` to visit each count. Inside the loop, use `if`, `else if`, and `else` to print one word per stop.

| Parcels waiting | Print |
| --- | --- |
| 0 | `empty` |
| 1 through 5 | `light` |
| More than 5 | `heavy` |

**Expected output**

```text
empty
light
light
heavy
heavy
```

## 2. Find the first overloaded stop

A stop is overloaded when it has **more than 5 parcels**.

1. Use a `for` loop with an index. The first stop is at index `0`, but its stop number is `1`.
2. When you find an overloaded stop, print its stop number and stop searching.
3. If you finish the search without finding one, print `All clear` once.

**Example.** In the first route below, stop 3 has exactly 5 parcels, so keep going. Stop 4 has 6 parcels. Print `Stop 4` and end the search there.

| Route | Output |
| --- | --- |
| `[0, 3, 5, 6, 10]` | `Stop 4` |
| `[7, 8]` | `Stop 1` |
| `[]` | `All clear` |

## 3. Unload the van

You have 10 parcels in a van. Each trip takes some parcels out. **Print the number left after each trip.**

```javascript
let parcel_count = 10;
const trolley = "large";
```

1. Use `switch` to set the trolley capacity. A `"small"` trolley carries 2 parcels and a `"large"` one carries 4.
2. In the `default` case, print `Unknown trolley` once and skip unloading.
3. Use a `while` loop for the trips. Each time, take a full load or all the remaining parcels if fewer are left.
4. Print the remaining count on its own line. Stop when the van is empty.

**Hint.** Start the capacity at zero. The loop can run only when both the parcel count and the capacity are positive.

### Example with a large trolley

| Trip | In the van before | Taken out | Number to print |
| --- | ---: | ---: | ---: |
| 1 | 10 | 4 | 6 |
| 2 | 6 | 4 | 2 |
| 3 | 2 | 2 | 0 |

On trip 3, only 2 parcels remain. Taking those 2 leaves exactly 0.

### Try these cases

| Starting parcels | Trolley | Expected output, one value per line |
| ---: | --- | --- |
| 10 | `"large"` | `6`, `2`, `0` |
| 10 | `"small"` | `8`, `6`, `4`, `2`, `0` |
| 10 | `"medium"` | `Unknown trolley` |
| 0 | `"large"` | No trips, so nothing is printed |
