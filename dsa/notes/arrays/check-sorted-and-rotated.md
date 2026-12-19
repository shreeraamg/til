# Check if Array is Sorted and Rotated

- **Solution:** [CheckSortedAndRotated.java](../../src/com/til/dsa/arrays/CheckSortedAndRotated.java)
- **Pattern:** Single-Pass Traversal (Circular Array / Invariant Counting)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given an integer array `nums` (`nums.length >= 1`), return `true` if it was originally sorted in **non-decreasing order** and then rotated some number of positions (including `0`). Otherwise, return `false`.

- Duplicates are allowed.

### Examples
- `[3, 4, 5, 1, 2]` → `true` *(was `[1, 2, 3, 4, 5]`, rotated)*
- `[2, 1, 3, 4]` → `false` *(no rotation makes this sorted)*
- `[1, 2, 3]` → `true` *(rotated by 0)*
- `[2, 2, 2]` → `true`
- `[1]` → `true`

## Trigger (How to Spot This Pattern)
- Problem mentions **"rotated," "circular,"** or **"wrap around"** and asks a **yes/no validation** question.
- Don't simulate every rotation (`O(n²)`). Look for the single rule that must hold around the circle and count how many times it breaks.

## Mental Model (The Clock Face Analogy)
Imagine writing the array values around a **clock face** so the last element wraps right back to index `0`.

As you walk clockwise around the circle, ask: *"How many times do I drop downhill (a **dip**, where `current > next`)?"*

- **0 dips:** Flat circle — all elements are equal (e.g. `[2, 2, 2]`). Valid.
- **1 dip:** Exactly one drop — either at the wrap-around (`[1, 2, 3]` drops from `3 → 1`) or where the rotation cut sits (`[3, 4, 5, 1, 2]` drops from `5 → 1`). Valid.
- **2+ dips:** Impossible to fix by any rotation. Return `false` immediately.

### Circular Wrap-Around Trick
Using `(i + 1) % n` behaves like a clock hand:
- For `i = 0` to `n - 2`: `(i + 1) % n` stays `i + 1`.
- For the last index `i = n - 1`: `n % n` resets cleanly to `0` (compares last element back to the first).

## Dry-Run Trace (`[3, 4, 5, 1, 2]`, `n = 5`)
- `i = 0`: `3 > 4` (`(0+1)%5 = 1`) → false (`dips = 0`)
- `i = 1`: `4 > 5` (`(1+1)%5 = 2`) → false (`dips = 0`)
- `i = 2`: `5 > 1` (`(2+1)%5 = 3`) → **true** (`dips = 1`)
- `i = 3`: `1 > 2` (`(3+1)%5 = 4`) → false (`dips = 1`)
- `i = 4`: `2 > 3` (`(4+1)%5 = 0`, wrap-around!) → false (`dips = 1`)
- **Result:** `dips < 2` → **`true`**.

## Gotchas / Edge Cases
- **Don't forget the wrap-around:** Skipping the `last → first` check fails on `[2, 1, 3, 4]` (only 1 internal dip `2 > 1`, but `4 > 2` is the 2nd dip that disqualifies it).
- **Use strict `>` (not `>=`):** Equal neighbors are allowed because the array is non-decreasing.
- **Bonus modulo formulas:**
  - Jump forward `k` steps: `(i + k) % n`
  - Step backward safely in Java: `(i - 1 + n) % n` (since `-1 % n` is `-1` in Java, not `n - 1`).