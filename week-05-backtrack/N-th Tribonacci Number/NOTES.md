Pattern: Fixed-window DP state compression (window size 3).

Shift Order: Compute curr = t0 + t1 + t2, then shift oldest-to-newest (t0 = t1; t1 = t2; t2 = curr;).

Common Mistake: Mixing up the index shift order and overwriting t0 before reading it into curr.