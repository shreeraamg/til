# Find the Missing Number

- **Solution:** [MissingNumber.java](../../src/com/til/dsa/arrays/MissingNumber.java)
- **Pattern:** Math (Gauss Sum Formula) / Bit Manipulation (XOR)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space *(both approaches)*

## Problem Statement
Given an array `nums` containing `n` **distinct** numbers taken from the range `[0, n]`, return the only number in the range that is missing from the array.

- Must run in `O(n)` time and `O(1)` extra space (no sorting or `HashSet`).

### Examples
- `[3, 0, 1]` → `2` *(range is `[0, 3]`)*
- `[0, 1]` → `2` *(range is `[0, 2]`)*
- `[9, 6, 4, 2, 3, 5, 7, 0, 1]` → `8`
- `[0]` → `1`

## Trigger (How to Spot This Pattern)
- Array holds distinct numbers from a **contiguous range `[0..n]` or `[1..n]`** with exactly **one** element missing.

---

## Approach 1: Gauss Sum Formula

### Mental Model (The Expected vs. Actual Bill Analogy)
Imagine you already know the exact **total bill** when everyone pays (`expectedSum`). You add up the cash actually in the register (`actualSum`). The difference (`expectedSum - actualSum`) is the exact amount the missing person owed.

- For the range `0` to `n`, Gauss's formula gives the expected total in `O(1)` time:
  `expectedSum = n * (n + 1) / 2`
- Loop once to compute `actualSum`.
- Return `expectedSum - actualSum`.

```java
static int missingNumber(int[] nums) {
    int actualSum = 0;
    for (int i : nums) {
        actualSum += i;
    }

    int expectedSum = nums.length * (nums.length + 1) / 2;

    return expectedSum - actualSum;
}
```

### Dry-Run Trace (`[3, 0, 1]`, `n = 3`)
- `actualSum`: `3 + 0 + 1` = `4`
- `expectedSum`: `3 * (3 + 1) / 2` = `12 / 2` = `6`
- **Result:** `6 - 4` = **`2`**

---

## Approach 2: XOR (Twin Cancellation — Same as *Single Number*)

### Mental Model (Connecting Back to `SingleNumber`)
If you mentally combine **every number in `nums`** with **every index in `[0..n]`**, every present number appears **twice** (once as an index, once as a value), and the **missing number appears only once**—turning it into the exact same problem as [Single Number](single-number.md).

- `a ^ a = 0` *(twins cancel out)*
- `a ^ 0 = a` *(zero changes nothing)*
- Order doesn't matter.

```java
static int missingNumberXor(int[] nums) {
    int result = nums.length;
    for (int i = 0; i < nums.length; i++) {
        result ^= i ^ nums[i];
    }
    return result;
}
```

### Dry-Run Trace (`[3, 0, 1]`, `n = 3`)
- **Start:** `result = 3` *(includes `n` since the loop only covers `0` to `n - 1`)*
- `i = 0`: `result = 3 ^ 0 ^ 3` → `0`
- `i = 1`: `result = 0 ^ 1 ^ 0` → `1`
- `i = 2`: `result = 1 ^ 2 ^ 1` → **`2`** *(survivor!)*

---

## Gotchas / Edge Cases
- **Integer overflow (Gauss Sum):** When `n >= 46,341`, `n * (n + 1)` overflows 32-bit `int` *before* dividing by `2`. For very large arrays in interviews, either cast to `long` (`(long) n * (n + 1) / 2`) or use the **XOR approach** (which never overflows).
- **Initialize `result = nums.length` (XOR):** The `for` loop indices only cover `0` to `n - 1`, so starting with `nums.length` ensures the full range `[0, n]` is included.
- **Zero is in the range:** Even though `0` adds nothing to `actualSum`, `nums.length` still counts it—so both approaches work automatically when `0` is the missing number (e.g., `[1, 2]` → returns `0`).