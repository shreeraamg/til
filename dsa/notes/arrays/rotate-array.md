# Rotate Array by K Steps (Right)

- **Solution:** [RotateArray.java](../../src/com/til/dsa/arrays/RotateArray.java)
- **Pattern:** Array Reversal (Three-Step Reversal — In-Place)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given an integer array `nums`, rotate the array to the **right** by `k` steps (`k >= 0`).

- Modify `nums` **in-place** with `O(1)` extra space.
- Aim for `O(n)` time.
- Handle `nums == null`, `nums.length <= 1`, and `k >= nums.length` cleanly.

### Examples
- `[1, 2, 3, 4, 5, 6, 7], k = 3` → `[5, 6, 7, 1, 2, 3, 4]`
- `[-1, -100, 3, 99], k = 2` → `[3, 99, -1, -100]`
- `[1, 2], k = 5` → `[2, 1]` *(since `5 % 2 = 1`)*
- `[1, 2, 3], k = 0` → `[1, 2, 3]`

## Trigger (How to Spot This Pattern)
- Asked to **rotate or shift** an array/string by `k` positions **in-place** without allocating a copy.

## Mental Model (The Deck of Cards Analogy)
Picture the array as a **deck of cards** split into two halves:
`[1, 2, 3, 4 | 5, 6, 7]` (`k = 3`, so the last 3 cards `[5, 6, 7]` must move to the front).

Instead of copying cards to a second table, flip them in three quick moves:
1. **Flip the entire deck:** `[7, 6, 5, 4, 3, 2, 1]` *(both halves are now on the correct sides, just backwards)*
2. **Flip the first `k` cards (`0` to `k - 1`):** `[5, 6, 7, 4, 3, 2, 1]`
3. **Flip the remaining cards (`k` to `n - 1`):** `[5, 6, 7, 1, 2, 3, 4]`

```java
if (nums == null || nums.length <= 1) return;

k %= nums.length;
if (k == 0) return;

reverse(nums, 0, nums.length - 1);
reverse(nums, 0, k - 1);
reverse(nums, k, nums.length - 1);
```

## Dry-Run Trace (`[1, 2, 3, 4, 5, 6, 7], k = 3`)
- `k = 3 % 7 = 3`
- `reverse(0, 6)` → `[7, 6, 5, 4, 3, 2, 1]`
- `reverse(0, 2)` → `[5, 6, 7, 4, 3, 2, 1]`
- `reverse(3, 6)` → `[5, 6, 7, 1, 2, 3, 4]`

## Gotchas / Edge Cases
- **Guard `nums` before `k % nums.length`:** Calling `k % nums.length` on `null` throws `NullPointerException`, and on `[]` throws `ArithmeticException: / by zero`.
- **Left rotation variant:** Reverse `(0, k - 1)`, then `(k, n - 1)`, then `(0, n - 1)` — same 3 flips, just reversed order.