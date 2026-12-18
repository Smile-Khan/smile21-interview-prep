Problem: Reverse char[] s in-place with $O(1)$ extra space.

Core Pattern: Two Pointers (converging from opposite ends).

Key Invariant: Everything outside [left, right] is already reversed and in its final position.Mental Model / Sketch:Plaintext
[h, e, l, l, o]

 ^           ^
left       right  -> swap, move inward until left >= right
Template (Java):
Javaint left = 0, right = s.length - 1;
while (left < right) {
    char tmp = s[left];
    s[left++] = s[right];
    s[right--] = tmp;
}

Complexity: Time $O(n)$ | Space $O(1)$ auxiliary.

Edge Cases to Remember:Length 1: left == right, loop doesn't run.Odd length: middle char stays put.Even length: stops when right < left.

Gotchas / Follow-ups:Recursion is not $O(1)$ space (call stack is $O(n)$).Prefer char tmp over XOR swap (readability + no aliasing bug if left == right).

In real text/Unicode (UTF-16 surrogate pairs like emojis), naive char swaps can split pairs.