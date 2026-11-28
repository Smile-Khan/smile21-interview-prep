MISTAKES I MADE

1. Brute-Force Attemp: every branch had a return, so the loop never advanced past i = 0. It wasnt brute force - it was "check first element, quite"

2. nums[i] < target -> return i + 1 ---> premature: you must keep scanning.

3. nums[i] > target -> return i - 1 ---> off by one; insert spot is i, not i - 1;

4. return -1 at the end --> unreachable and wrong; should be nums.length.

5. Binary-Search attemp: high = nums.length (half-open init) combined with while(low <= high> and high = mid - 1 (closed -style loop)) -> out-of bounds when mid == nums.length;

6. return mid + 1 on a match - confused index with insert position.

7. return -1 after the loop -- insert position is low, never -1

Rules to write down

R1. In a brute force loop, return inside the loop is only valid if that element alone answers the question. If you need to look at later elements. you cannot return yet.
Ask: "have i seen enough to be certain?" if no-- continue

R2. Insert Position" = lower bound = first index where nums[i] >= target. This is single predicate replcaes the messy == / < / > split. if no element satisfies it, the answer is nums.length.


R3. Off-by-one check: for insert problem: the answer is the index where the target goes, which is the same as the index of the first element >= target. Never i - 1 never i + 1 (unless you've verified the next element)

R4. -1 is never a valid answer for insert-position / lower-bound problems. If you find yourself writing return -1 in those, stop - the correct fallback is low or nums.length

R5. On an exact match, return mid - not mid +1. the found element's index is the insert position.