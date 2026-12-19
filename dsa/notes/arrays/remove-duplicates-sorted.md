# Remove Duplicates from Sorted Array

- **Solution:** [RemoveDuplicatesSorted.java](../../src/com/til/dsa/arrays/RemoveDuplicatesSorted.java)
- **Pattern:** Two Pointers (Slow / Fast — In-Place Modification)
- **Time / Space Complexity:** `O(n)` time, `O(1)` extra space

## Problem Statement
Given an integer array `nums` sorted in **non-decreasing order**, remove duplicates **in-place** so each unique element appears only once, preserving relative order.

- Return `k`, the number of unique elements.
- The first `k` slots of `nums` must hold the unique elements in sorted order. Everything beyond index `k - 1` does not matter.
- Do **not** allocate a second array or `HashSet`.
- Handle `nums == null` or `nums.length == 0` (return `0`).

### Examples
- `[1, 1, 2]` → returns `2`, first 2 elements: `[1, 2]`
- `[0, 0, 1, 1, 1, 2, 2, 3, 3, 4]` → returns `5`, first 5 elements: `[0, 1, 2, 3, 4]`
- `[1, 1, 1]` → returns `1`, first element: `[1]`
- `[5]` → returns `1`, first element: `[5]`

## Trigger (How to Spot This Pattern)
- Array is **already sorted** (so duplicates sit right next to each other).
- Asked to filter/compact elements **in-place** with `O(1)` extra space.

## Mental Model (The Bookkeeper Analogy)
Picture a bookkeeper sorting a pile of papers on a desk using **two hands**:

- **Left hand (`count` / slow) — The Writer:** Points to the last unique value safely placed at the front.
- **Right hand (`i` / fast) — The Scout:** Walks forward from index `1` inspecting every new number.

### The Only 2 Rules
1. `nums[i] == nums[count]`: Duplicate of the last unique number kept → ignore, let the Scout keep walking.
2. `nums[i] != nums[count]`: Brand-new unique value → move the Writer forward by 1 (`++count`) and write `nums[i]` there.

## Dry-Run Trace (`[1, 1, 2]`)
- **Start:** `count = 0` (`nums[0] = 1` is already safe).
- `i = 1`: `nums[1]` is `1`. Matches `nums[count]` (`1`) → skip.
- `i = 2`: `nums[2]` is `2`. Different from `nums[count]` (`1`) → `++count` (`1`), write `nums[1] = 2`.
- **End:** Array front is `[1, 2]`, `count = 1`. Return `count + 1` = **`2`**.

## Gotchas / Edge Cases
- **Empty or `null` array:** Guard with `if (nums == null || nums.length == 0) return 0;` at the top, otherwise `count + 1` wrongly returns `1`.
- **Return `count + 1`, not `count`:** `count` is a 0-based index, not a count of elements.
- **Pre-increment matters:** Use `nums[++count] = nums[i]`, not `count++` — you must advance to the next open slot *before* writing so you don't overwrite the previous unique value.