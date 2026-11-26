# Longest Substring Without Repeating Characters

## Problem

Find the length of the longest contiguous substring whose characters are all unique.

## Pattern

Use a **variable-size sliding window** with:

- A left pointer
- A right pointer
- A `HashSet` (or frequency array) to track characters in the window

## Core Invariant

Every character in the window `[left, right]` is unique.

## Approach

1. Move `right` through the string.
2. Read `ch = s.charAt(right)`.
3. If `ch` is already in the window:
   - Remove `s.charAt(left)` from the set.
   - Increment `left`.
   - Repeat until `ch` is no longer in the window.
4. Add `ch` to the set.
5. Update `maxLength` after shrinking the window:

```java
maxLength = Math.max(maxLength, right - left + 1);
```

## Complexity

- **Time:** `O(n)` - each character enters and leaves the window at most once
- **Space:** `O(min(n, Σ))` - `Σ` is the size of the character alphabet

## Common Mistakes

- Calculate the window length **after** moving `left`.
- Use `contains`, not `contians`.
- Import `HashSet` when needed:

```java
import java.util.HashSet;
```

## Next Optimization

Store each character's last-seen index in a `HashMap<Character, Integer>` or an `int[128]` array. This lets `left` jump directly forward:

```java
left = Math.max(left, lastIndex + 1);
```