# Largest and Second Largest Element

- **Solution:** [LargestAndSecondLargest.java](../../src/com/til/dsa/arrays/LargestAndSecondLargest.java)
- **Pattern:** Single-Pass Traversal (State Tracking)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given an integer array `nums`, find and return both the **largest** and the **second largest distinct** element in a **single pass**.

- Do **not** sort or mutate the array.
- Do **not** iterate twice.
- Elements can be any 32-bit signed `int` (`Integer.MIN_VALUE` to `Integer.MAX_VALUE`).

### Return Contract
- `nums == null` or `nums.length == 0` → return `null`
- `nums.length == 1` (e.g. `[7]`) → return `[7, null]`
- All elements equal (e.g. `[5, 5, 5]`) → return `[5, null]`
- Array contains `Integer.MIN_VALUE` (e.g. `[10, Integer.MIN_VALUE]`) → return `[10, Integer.MIN_VALUE]`
- General case (e.g. `[-10, -3, -20, 10, -2, -15, 8]`) → return `[10, 8]`

## Trigger (How to Spot This Pattern)
- Asked for top 2 (or fixed small number of) distinct extremes in **one pass** without sorting or extra memory.

## Mental Model (The Podium Analogy)
Picture an **empty podium** with a 1st-place chair (`largest`) and a 2nd-place chair (`secondLargest`).

- If a new element beats 1st place (`i > largest`), the old champion shifts down to 2nd place, and the newcomer takes 1st.
- Otherwise, to sit in the **2nd-place chair**, you must pass two gates:
  1. **Strictly below 1st place:** `i < largest` (ignores duplicates of the champion).
  2. **Either the chair is empty OR you beat the person currently sitting there:**
     `(secondLargest == null || i > secondLargest)`

```java
else if (i < largest && (secondLargest == null || i > secondLargest)) {
    secondLargest = i;
}
```

## Dry-Run Trace (`[10, Integer.MIN_VALUE]`)
- **Start:** `largest = 10`, `secondLargest = null` (2nd-place chair is empty).
- `i = 10`: Not `> 10`, not `< 10` → skip.
- `i = Integer.MIN_VALUE`:
  - Not `> 10`.
  - Is `< 10`? **Yes.**
  - Is `secondLargest == null`? **Yes** → Java short-circuits `||` and seats `Integer.MIN_VALUE` immediately without comparing!
- **Result:** `[10, -2147483648]`.

## Gotchas / Edge Cases
- **Never use `Integer.MIN_VALUE` as a "not found" sentinel:** You won't be able to tell the difference between "no second largest exists" and "the second largest actually IS `Integer.MIN_VALUE`." Use `Integer secondLargest = null`.
- **Short-circuit order matters:** Always put `secondLargest == null` *before* `i > secondLargest`. Flipping them throws a `NullPointerException` when unboxing `null`.