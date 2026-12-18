Pattern: 1D DP with rolling state (state compression).

Recurrence: curr = prev1 + prev2; shift prev2 = prev1, prev1 = curr.

Trap: Don't allocate new int[n + 1] unless you need the full table; don't use plain recursion without memoization.