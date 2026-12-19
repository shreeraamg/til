# Move Zeroes to End

- **Solution:** [MoveZeroesToEnd.java](../../src/com/til/dsa/arrays/MoveZeroesToEnd.java)
- **Pattern:** Two Pointers (Slow / Fast — In-Place Swapping)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given an integer array `nums`, move all `0`s to the **end** of the array while maintaining the **relative order** of the non-zero elements.

- Modify `nums` **in-place** (no extra array).
- Handle `nums == null` or `nums.length <= 1` cleanly.

### Examples
- `[0, 1, 0, 3, 12]` → `[1, 3, 12, 0, 0]`
- `[0]` → `[0]`
- `[1, 2, 3]` → `[1, 2, 3]`
- `[0, 0, 1]` → `[1, 0, 0]`

## Trigger (How to Spot This Pattern)
- Asked to **partition or push** a specific value (like `0`) to one end **in-place** while preserving the relative order of the remaining elements.

## Mental Model (The Movie Theater Seats Analogy)
Picture a row of seats containing **people** (non-zero elements) and **empty seats** (`0`s). As the usher, you want everyone shifted to the front in the **same order**, leaving all empty seats at the back:

- **`i` (The Flashlight):** Scans left to right looking for the next seated person (`nums[i] != 0`).
- **`writeIndex` (The Frontmost Empty Seat):** Points to the earliest open seat where the next person should sit.

Whenever you find a person (`nums[i] != 0`):
1. If they aren't already in the frontmost seat (`i != writeIndex`), swap them into `writeIndex`—their old seat naturally becomes empty.
2. Advance `writeIndex++` to the next seat.

```java
if (nums[i] != 0) {
    if (i != writeIndex) { // avoids unnecessary self-swaps
        int temp = nums[i];
        nums[i] = nums[writeIndex];
        nums[writeIndex] = temp;
    }
    writeIndex++;
}
```

## Dry-Run Trace (`[0, 1, 0, 3, 12]`)
- `i = 0` (`0`): skip (`writeIndex = 0`)
- `i = 1` (`1`): swap with index `0` → `[1, 0, 0, 3, 12]`, `writeIndex = 1`
- `i = 2` (`0`): skip
- `i = 3` (`3`): swap with index `1` → `[1, 3, 0, 0, 12]`, `writeIndex = 2`
- `i = 4` (`12`): swap with index `2` → `[1, 3, 12, 0, 0]`, `writeIndex = 3`

## Gotchas / Edge Cases
- **Avoid self-swaps:** When the array starts with non-zero elements (e.g. `[1, 2, 3]`), `i == writeIndex` — guard with `if (i != writeIndex)` to skip pointless writes.
- **Swap vs. Overwrite:** Swapping does everything in **1 pass**. Overwriting non-zeroes and filling trailing zeroes takes **2 passes** (still `O(n)`, though slightly fewer writes when zeroes are rare).
- **Null / empty / single element:** Return early with `if (nums == null || nums.length <= 1) return;`.