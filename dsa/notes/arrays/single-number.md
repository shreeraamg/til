# Single Number

- **Solution:** [SingleNumber.java](../../src/com/til/dsa/arrays/SingleNumber.java)
- **Pattern:** Bit Manipulation (XOR)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given a non-empty integer array `nums`, every element appears **twice** except for **one**. Find that single one.

- Must run in `O(n)` time and `O(1)` extra space (no `HashMap`, `HashSet`, or sorting).

### Examples
- `[2, 2, 1]` → `1`
- `[4, 1, 2, 1, 2]` → `4`
- `[1]` → `1`

## Trigger (How to Spot This Pattern)
- Problem states **every element appears an even number of times (twice)** except **one unique element** and asks for `O(1)` extra space.

## Mental Model (The Light Switch / Twin Cancellation Analogy)
Think of XOR (`^`) as a **self-canceling toggle**:
- **Rule 1 (`a ^ a = 0`):** Two identical numbers cancel each other out completely.
- **Rule 2 (`a ^ 0 = a`):** XORing with `0` changes nothing.
- **Rule 3 (Order doesn't matter):** `4 ^ 1 ^ 2 ^ 1 ^ 2` is the same as `4 ^ (1 ^ 1) ^ (2 ^ 2)` = `4 ^ 0 ^ 0` = **`4`**.

```java
static int singleNumber(int[] nums) {
    int result = 0;

    for (int num : nums) {
        result ^= num;
    }

    return result;
}
```

## Dry-Run Trace (`[4, 1, 2, 1, 2]`)
- **Start:** `result = 0`
- `4`: `0 ^ 4 = 4`
- `1`: `4 ^ 1 = 5` *(bit states mixed)*
- `2`: `5 ^ 2 = 7`
- `1`: `7 ^ 1 = 6` *(cancels the earlier `1`)*
- `2`: `6 ^ 2 = 4` *(cancels the earlier `2`)*
- **Return:** **`4`**

## Gotchas / Edge Cases
- **When XOR does NOT work:** If the other elements appear **3 times** instead of 2 (LeetCode *Single Number II*), `a ^ a ^ a = a` (doesn't cancel to `0`). You need bit counting mod 3 instead.
- **Related problem:** Combine `nums` with indices `0..n` to turn *Missing Number* into this exact same cancellation pattern (with zero risk of integer overflow).