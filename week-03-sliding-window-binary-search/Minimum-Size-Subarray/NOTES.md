# Minimum Size Subarray Sum

## Problem & Pattern

**Shortest contiguous subarray with sum >= target** → **Shortest-window Sliding Window** (left and right pointers + running sum).

## Core Invariant

Expand `right` to grow `sum` toward `target`. Whenever `sum >= target`, the current window is valid—record its length and shrink from `left` while `sum >= target` to find a shorter valid window.

## Key Steps

1. Initialize `sum = 0`, `left = 0`, and `minLength = Integer.MAX_VALUE`.
2. Expand `right` and add `nums[right]` to `sum`.
3. While `sum >= target`:
   - Update `minLength = Math.min(minLength, right - left + 1)`
   - Subtract `nums[left]`, and increment `left`.
4. Return `minLength == Integer.MAX_VALUE ? 0 : minLength`.

## Complexity

- **Time:** $O(N)$ — each element enters and leaves the window at most once.
- **Space:** $O(1)$.

## My Mistakes to Watch For

- Shrink while `sum >= target`, **not** `sum > target`—a window equal to `target` is already valid and can still shrink.
- Declare `sum = 0` **outside** the for loop (not `int sum += ...` inside).
- Initialize `minLength = Integer.MAX_VALUE` (never `0`), and only update it when `sum >= target`.

## Next Optimization to Remember

If negative numbers were allowed, standard sliding window loses monotonicity; instead use **prefix sums + binary search** ($O(N \log N)$) or a **monotonic deque** ($O(N)$).