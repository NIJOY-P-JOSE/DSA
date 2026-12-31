# 438. Find All Anagrams in a String

**LeetCode:** [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/)  
**Difficulty:** Medium  
**Topics:** String, Hash Table, Sliding Window  
**Pattern:** Fixed-Size Sliding Window + Character Frequency Array  
**Language:** Java  
**Status:** Solved

---

## 1. Problem Statement

Given two strings `s` and `p`, return an array of all the starting indices of `p`'s anagrams in `s`.

An anagram is formed by rearranging the characters of a string. Two strings are anagrams if they contain exactly the same characters with the same frequencies, regardless of their order.

### Examples

**Example 1:**

```text
Input:  s = "cbaebabacd"
        p = "abc"

Output: [0, 6]

Explanation:
"cba" at index 0 is an anagram of "abc".
"bac" at index 6 is an anagram of "abc".
```

**Example 2:**

```text
Input:  s = "abab"
        p = "ab"

Output: [0, 1, 2]

Explanation:
"ab" at index 0 is an anagram of "ab".
"ba" at index 1 is an anagram of "ab".
"ab" at index 2 is an anagram of "ab".
```

### Constraints

- `1 <= s.length, p.length <= 3 * 10^4`
- `s` and `p` consist of lowercase English letters.

---

## 2. Quick Revision

**Core idea:** Find every substring of `s` whose character frequencies match the frequencies of `p`.

Since every anagram of `p` has exactly the same length as `p`, we use a **fixed-size sliding window**.

### Approach

1. Create two frequency arrays of size 26.
2. Store the character frequencies of `p` and the initial window of `s`.
3. Compare both frequency arrays.
4. Slide the window one character at a time.
5. Add the incoming character and remove the outgoing character.
6. Whenever the frequencies match, store the starting index of that window.
7. Return all matching indices.

**Important difference from LeetCode 567:**

| 567. Permutation in String | 438. Find All Anagrams |
|---|---|
| Return `true` or `false` | Return all matching indices |
| Stop after the first match | Continue searching for every match |
| Fixed-size window | Fixed-size window |
| Frequency array | Frequency array |

---

## 3. Pattern Recognition

### Why Fixed-Size Sliding Window?

The problem asks us to find anagrams of `p` inside `s`.

Every anagram of `p` must have the same length as `p`.

For example:

```text
p = "abc"
```

Possible anagrams:

```text
abc
acb
bac
bca
cab
cba
```

Every permutation has length 3.

Therefore:

```text
Window Size = p.length()
```

We don't need to consider substrings of different lengths.

### Recognition Triggers

Look for these clues:

- Find anagrams inside another string.
- Compare character frequencies.
- Find all substrings of a particular length.
- Find every occurrence of a permutation.
- Maintain a window while adding and removing characters.

These clues often indicate **Fixed-Size Sliding Window + Frequency Array**.

---

## 4. Key Observation

Two strings are anagrams if their character frequencies are identical.

For example:

```text
p = "abc"
window = "cba"
```

Frequency comparison:

| Character | `p` | `window` |
|---|---:|---:|
| a | 1 | 1 |
| b | 1 | 1 |
| c | 1 | 1 |
| Other characters | 0 | 0 |

Both frequency arrays are identical.

Therefore, `"cba"` is an anagram of `"abc"`.

**Important:** Character order does not matter, but character frequency does.

---

## 5. Approach: Frequency Array + Sliding Window

Since both strings contain only lowercase English letters, we can use an integer array of size 26.

```java
int[] pFreq = new int[26];
int[] window = new int[26];
```

Each array index represents a lowercase character.

| Character | Array Index |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| ... | ... |
| z | 25 |

We use:

```java
s.charAt(i) - 'a'
```

to convert a character into its corresponding array index.

### Step 1: Initialize variables

```java
int[] pFreq = new int[26];
int[] window = new int[26];

List<Integer> result = new ArrayList<>();

int n = p.length();
int m = s.length();
```

- `pFreq` stores the frequencies of characters in `p`.
- `window` stores the frequencies of the current window in `s`.
- `result` stores the starting indices of matching windows.
- `n` represents the length of `p`.
- `m` represents the length of `s`.

### Step 2: Handle the length condition

```java
if(n > m)
    return result;
```

If `p` is longer than `s`, there cannot be any anagram of `p` inside `s`.

Return the empty list immediately.

### Step 3: Build the frequency arrays

```java
for(int i = 0; i < n; i++){
    pFreq[p.charAt(i) - 'a']++;
    window[s.charAt(i) - 'a']++;
}
```

This loop performs two operations simultaneously:

1. Counts the character frequencies of `p`.
2. Counts the first `n` characters of `s`, which form the initial window.

For example:

```text
s = "cbaebabacd"
p = "abc"

Initial window = "cba"
```

### Step 4: Check the initial window

```java
if(Arrays.equals(pFreq, window)){
    result.add(0);
}
```

`Arrays.equals()` compares the contents of both frequency arrays.

If they match, the initial window is an anagram of `p`.

Since the initial window starts at index `0`, we add `0` to the result.

### Step 5: Slide the window

```java
for(int right = n; right < m; right++){
    window[s.charAt(right) - 'a']++;

    window[s.charAt(right - n) - 'a']--;

    if(Arrays.equals(pFreq, window)){
        result.add(right - n + 1);
    }
}
```

This is the main part of the solution.

When the window moves one position to the right:

**A. Add the incoming character**

```java
window[s.charAt(right) - 'a']++;
```

The character at index `right` enters the window, so we increase its frequency.

**B. Remove the outgoing character**

```java
window[s.charAt(right - n) - 'a']--;
```

The character at index `right - n` leaves the window, so we decrease its frequency.

**C. Compare the frequencies**

```java
if(Arrays.equals(pFreq, window)){
    result.add(right - n + 1);
}
```

If the frequencies match, the current window is an anagram.

We calculate its starting index and add it to the result.

### Step 6: Return all matching indices

```java
return result;
```

Unlike LeetCode 567, we cannot stop after finding the first match.

We must continue sliding until every possible window has been checked.

---

## 6. Visual Dry Run

Consider:

```text
s = "cbaebabacd"
p = "abc"
```

The length of `p` is 3.

Therefore:

```text
Window Size = 3
```

We compare every substring of length 3 against the frequency array of `"abc"`.

### Window Movement

```text
s = c b a e b a b a c d
    └─────┘
      cba
```

The first window is `"cba"`.

It is an anagram of `"abc"`.

Add index `0`.

Now move the window:

```text
s = c b a e b a b a c d
      └─────┘
        bae
```

The incoming character is `e`, and the outgoing character is `c`.

The new window is `"bae"`, which is not an anagram.

Continue:

| Window | Starting Index | Match? |
|---|---:|---|
| cba | 0 | Yes |
| bae | 1 | No |
| aeb | 2 | No |
| eba | 3 | No |
| bab | 4 | No |
| aba | 5 | No |
| bac | 6 | Yes |
| acd | 7 | No |

### Frequency comparison for matching windows

**Window 1: `"cba"`**

| Character | `p = abc` | `cba` |
|---|---:|---:|
| a | 1 | 1 |
| b | 1 | 1 |
| c | 1 | 1 |

Match found at index `0`.

**Window 2: `"bac"`**

| Character | `p = abc` | `bac` |
|---|---:|---:|
| a | 1 | 1 |
| b | 1 | 1 |
| c | 1 | 1 |

Match found at index `6`.

Final result:

```text
[0, 6]
```

---

## 7. Java Implementation

### My Solution

```java
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        int[] pFreq = new int[26];
        int[] window = new int[26];

        List<Integer> result = new ArrayList<>();

        int n = p.length();
        int m = s.length();

        if(n > m)
            return result;

        for(int i = 0; i < n; i++){
            pFreq[p.charAt(i) - 'a']++;
            window[s.charAt(i) - 'a']++;
        }

        if(Arrays.equals(pFreq, window)){
            result.add(0);
        }

        for(int right = n; right < m; right++){
            window[s.charAt(right) - 'a']++;
            window[s.charAt(right - n) - 'a']--;

            if(Arrays.equals(pFreq, window)){
                result.add(right - n + 1);
            }
        }

        return result;
    }
}
```

**Note:** The implementation uses `List`, `ArrayList`, and `Arrays` from `java.util`, as supported by LeetCode's Java environment.

---

## 8. Understanding the Important Index Calculations

Three expressions are particularly important in this solution.

### 1. Incoming character

```java
s.charAt(right)
```

The character at `right` is the new character entering the window.

### 2. Outgoing character

```java
s.charAt(right - n)
```

The window has length `n`. Therefore, when a new character enters, the character at `right - n` leaves.

### 3. Starting index

```java
right - n + 1
```

The current window ends at `right` and has length `n`.

Therefore:

```text
Starting Index = Ending Index - Window Size + 1
```

Example:

```text
right = 8
n = 3

Starting Index = 8 - 3 + 1
               = 6
```

So the current window starts at index `6`.

---

## 9. Complexity Analysis

Let:

- `m` = length of `s`.
- `n` = length of `p`.

| Operation | Time Complexity |
|---|---|
| Initialize frequency arrays | O(n) |
| Build initial window | O(n) |
| Slide through `s` | O(m × 26) |
| Compare frequency arrays | O(26) per window |

Since the array always has 26 elements, its comparison takes constant time.

**Overall Time Complexity: O(m)**

**Auxiliary Space Complexity: O(1)**

We use two arrays of fixed size 26. The output list requires additional O(k) space, where `k` is the number of matching indices. This output space is excluded from auxiliary space complexity.

---

## 10. Common Mistakes

1. **Using a variable-size window:** Every anagram must have the same length as `p`. Use a fixed-size window.
2. **Forgetting the initial window:** The first window starts at index `0`, so check it before sliding.
3. **Not removing the outgoing character:** This causes the frequency array to contain characters from previous windows.
4. **Using the wrong starting index:** Use `right - n + 1`, not `right`.
5. **Returning immediately after a match:** We need all matching indices, so continue searching.
6. **Checking only whether characters exist:** Frequencies must match, not just character presence.

---

## 11. Related Problems

| Problem | Pattern |
|---|---|
| [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Fixed-Size Sliding Window + Frequency Array |
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Variable-Size Sliding Window |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Variable-Size Sliding Window |
| [1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) | Fixed-Size Sliding Window |

### Connection with Problem 567

Both 567 and 438 use the same core technique:

```text
Build frequency arrays
        ↓
Create initial window
        ↓
Compare frequencies
        ↓
Slide the window
        ↓
Add incoming character
        ↓
Remove outgoing character
        ↓
Compare again
```

The only major difference is the result handling:

- **567:** Return `true` when the first matching window is found.
- **438:** Store every matching window's starting index.

---

## 12. Placement Takeaways

After solving 567 and 438, the fixed-size sliding window pattern should become more familiar.

Key concepts to remember:

- Identify when the window size is fixed.
- Use frequency arrays for lowercase English character comparisons.
- Update only the incoming and outgoing elements.
- Calculate the starting index correctly.
- Continue searching when the problem asks for all matches.
- Understand the difference between checking whether a match exists and collecting every match.

### Pattern Cheat Sheet

| Problem Clue | Technique |
|---|---|
| Find a permutation | Fixed-Size Sliding Window |
| Find all anagrams | Fixed-Size Sliding Window |
| Compare character frequencies | Frequency Array |
| Find every matching substring | Store starting indices |
| Window moves by one position | Add incoming, remove outgoing |

**Core takeaway:** When a problem asks you to find anagrams inside a string, think of character frequency matching with a fixed-size sliding window.
