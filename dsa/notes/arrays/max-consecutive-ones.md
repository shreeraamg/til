# Max Consecutive Ones

- **Solution:** [MaxConsecutiveOnes.java](../../src/com/til/dsa/arrays/MaxConsecutiveOnes.java)
- **Pattern:** Single-Pass Traversal (Running Streak Counter)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given a binary array `nums` (containing only `0`s and `1`s), return the **maximum number of consecutive `1`s** in the array.

- Must run in `O(n)` time and `O(1)` extra space.
- Handle `nums == null` or `nums.length == 0` gracefully (return `0`).

### Examples
- `[1, 1, 0, 1, 1, 1]` → `3`
- `[1, 0, 1, 1, 0, 1]` → `2`
- `[0, 0, 0]` → `0`
- `[1, 1, 1, 1]` → `4`

## Trigger (How to Spot This Pattern)
- Asked for the **longest continuous streak** matching a simple condition in a single pass.

## Mental Model (The Habit Streak Counter Analogy)
Think of a daily habit tracker app:
- **`count` (Current Streak):** Increments by `1` every time you see a `1`.
- **`max` (Best Streak):** Your personal record. Whenever you hit a `0` (a missed day), check if your current streak beat your record (`max = Math.max(max, count)`), then reset `count = 0`.
- **End-of-array check:** If you finish the array while still on a streak, the `else` block never ran—so return `Math.max(count, max)`.

```java
static int findMaxConsecutiveOnes(int[] nums) {
    if (nums == null) return 0;

    int max = 0;
    int count = 0;

    for (int num : nums) {
        if (num == 1) {
            count++;
        } else {
            max = Math.max(max, count);
            count = 0;
        }
    }

    return Math.max(count, max);
}
```

## Dry-Run Trace (`[1, 1, 0, 1, 1, 1]`)
- `1`: `count = 1`, `max = 0`
- `1`: `count = 2`, `max = 0`
- `0`: `max = Math.max(0, 2) = 2`, `count = 0`
- `1`: `count = 1`, `max = 2`
- `1`: `count = 2`, `max = 2`
- `1`: `count = 3`, `max = 2`
- **Return:** `Math.max(3, 2)` = **`3`**

## Gotchas / Edge Cases
- **Forgetting the final `Math.max(count, max)`:** Returning just `max` fails whenever the longest streak ends at the last element (like `[1, 1, 0, 1, 1, 1]` or `[1, 1, 1, 1]`).