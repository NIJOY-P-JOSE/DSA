 
# 567. Permutation in String

**LeetCode:** [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/)  
**Difficulty:** Medium  
**Topics:** String, Hash Table, Sliding Window  
**Pattern:** Fixed-Size Sliding Window + Character Frequency Array  
**Language:** Java  
**Status:** Solved

---

## 1. Problem Statement

Given two strings `s1` and `s2`, return `true` if `s2` contains a permutation of `s1`. Otherwise, return `false`.

A permutation means the characters can appear in any order, but their frequencies must remain the same.

### Examples

**Example 1:**
```text
Input:  s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: "ba" is a permutation of "ab".
```

**Example 2:**
```text
Input:  s1 = "ab", s2 = "eidboaoo"
Output: false
```

### Constraints

- `1 <= s1.length, s2.length <= 10^4`
- Both strings contain lowercase English letters.

---

## 2. Quick Revision

**Main observation:**

Two strings are permutations of each other if they contain exactly the same characters with exactly the same frequencies.

For example:

```text
s1 = "ab"
s2 = "ba"

Frequency of 'a' = 1
Frequency of 'b' = 1
```

The order is different, but the character frequencies are identical.

**Approach:**

1. Create a frequency array for `s1`.
2. Create another frequency array for the first window of `s2`.
3. Compare both frequency arrays.
4. Slide the window one character at a time.
5. Add the incoming character and remove the outgoing character.
6. Return `true` whenever both frequency arrays match.

**Important:** The window size is always `s1.length()`.

---

## 3. Pattern Recognition

### Why Sliding Window?

We need to find a substring in `s2` that has exactly the same length and character frequencies as `s1`.

Since every permutation of `s1` has the same length as `s1`, we can use a fixed-size window.

### Recognition Triggers

Look for these clues:

- Finding a permutation inside a string.
- Finding anagrams in another string.
- Comparing character frequencies.
- Searching for a substring of a fixed length.

These clues often indicate **Fixed-Size Sliding Window**.

---

## 4. Key Observation

Suppose:

```text
s1 = "ab"
s2 = "eidbaooo"
```

The length of `s1` is 2.

Therefore, we only need to check substrings of length 2 in `s2`.

```text
ei → id → db → ba → ao → oo → oo
```

Instead of counting the characters from scratch for every substring, we maintain the frequency of the current window.

When the window moves:

- One new character enters.
- One old character leaves.

We only need to update those two characters.

---

## 5. Approach: Frequency Array + Fixed-Size Sliding Window

Since the strings contain only lowercase English letters, we can use an integer array of size 26.

```java
int[] s1Freq = new int[26];
int[] window = new int[26];
```

The character index is calculated using:

```java
s.charAt(i) - 'a'
```

For example:

| Character | Index |
|---|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| z | 25 |

### Step 1: Handle the length condition

```java
int n = s1.length();
int m = s2.length();

if(n > m)
    return false;
```

If `s1` is longer than `s2`, it is impossible for `s2` to contain a permutation of `s1`.

### Step 2: Build the frequency array of s1

```java
for(int i = 0; i < n; i++)
    s1Freq[s1.charAt(i) - 'a']++;
```

This records how many times each character appears in `s1`.

### Step 3: Build the initial window

```java
for(int i = 0; i < n; i++)
    window[s2.charAt(i) - 'a']++;
```

We initially consider the first `n` characters of `s2`.

The window size is equal to `s1.length()`.

### Step 4: Compare the initial window

```java
if(Arrays.equals(s1Freq, window))
    return true;
```

`Arrays.equals()` compares the contents of both arrays.

If all 26 frequency counts match, the current substring is a permutation of `s1`.

### Step 5: Slide the window

```java
for(int right = n; right < m; right++){
    window[s2.charAt(right) - 'a']++;

    window[s2.charAt(right - n) - 'a']--;

    if(Arrays.equals(s1Freq, window))
        return true;
}
```

This is the main sliding window operation.

**Incoming character:**

```java
window[s2.charAt(right) - 'a']++;
```

Adds the new character entering the window.

**Outgoing character:**

```java
window[s2.charAt(right - n) - 'a']--;
```

Removes the character leaving the window.

The window size remains unchanged.

### Step 6: Return false

```java
return false;
```

If none of the windows matches the frequency array of `s1`, no permutation exists in `s2`.

---

## 6. Dry Run

Consider:

```text
s1 = "ab"
s2 = "eidbaooo"
```

**Target frequency:**

```text
a = 1
b = 1
```

Window size = 2.

| Window | Incoming | Outgoing | Result |
|---|---|---|---|
| ei | Initial | - | No match |
| id | d | e | No match |
| db | b | i | No match |
| ba | a | d | Match! |

When the window becomes `"ba"`:

```text
Target (ab):  a = 1, b = 1
Window (ba):  a = 1, b = 1
```

Both frequency arrays are equal.

Therefore:

```text
Output: true
```

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if(n > m)
            return false;

        int[] s1Freq = new int[26];
        int[] window = new int[26];

        for(int i = 0; i < n; i++)
            s1Freq[s1.charAt(i) - 'a']++;

        for(int i = 0; i < n; i++)
            window[s2.charAt(i) - 'a']++;

        if(Arrays.equals(s1Freq, window))
            return true;

        for(int right = n; right < m; right++){

            window[s2.charAt(right) - 'a']++;

            window[s2.charAt(right - n) - 'a']--;

            if(Arrays.equals(s1Freq, window))
                return true;
        }

        return false;
    }
}
```

---

## 8. Understanding the Window Movement

Consider this initial window:

```text
s2 = e i d b a o o o
     └───┘
      ei
```

Move one step to the right:

```text
s2 = e i d b a o o o
       └───┘
        id
```

What changed?

```text
Added:   d
Removed: e
```

The code performs exactly these operations:

```java
window[s2.charAt(right) - 'a']++;

window[s2.charAt(right - n) - 'a']--;
```

**Why `right - n`?**

The current window has length `n`. When a new character at index `right` enters, the character at index `right - n` is the one that leaves.

This keeps the window size fixed.

---

## 9. Complexity Analysis

Let:

- `n` = length of `s1`
- `m` = length of `s2`

| Operation | Time Complexity |
|---|---|
| Build `s1Freq` | O(n) |
| Build initial window | O(n) |
| Slide through `s2` | O(m × 26) |
| Compare frequency arrays | O(26) per comparison |

Since the alphabet contains exactly 26 lowercase English letters, 26 is a constant.

**Time Complexity: O(m)**

**Space Complexity: O(1)**

We use two arrays of size 26, regardless of the input string lengths.

---

## 10. Common Mistakes

1. **Using a variable-size window:** The required substring must have exactly the same length as `s1`. A fixed-size window is appropriate.
2. **Forgetting to remove the outgoing character:** This causes the frequency array to accumulate characters from previous windows.
3. **Using the wrong outgoing index:** `right - n` identifies the character leaving the current window.
4. **Checking only character presence:** Having the same characters is not enough; their frequencies must also match.
5. **Forgetting the initial window:** The first window must be checked before sliding begins.

---

## 11. Related Problems

| Problem | Pattern |
|---|---|
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Variable-Size Sliding Window |
| [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | Fixed-Size Sliding Window + Frequency Array |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Variable-Size Sliding Window |
| [1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) | Fixed-Size Sliding Window |

**Next recommended problem:** 438. Find All Anagrams in a String.

It uses almost the same frequency-array and fixed-size sliding-window logic. The main difference is that instead of returning `true` or `false`, we need to collect every matching starting index.

---

## 12. Placement Takeaways

- Recognize when a problem requires a fixed-size window.
- Use frequency arrays when dealing with lowercase English letters.
- Understand how to add an incoming element and remove an outgoing element.
- Compare frequency arrays to identify anagrams and permutations.
- Avoid recalculating the entire window when only two elements change.

**Core Pattern to Remember:**

```text
Build target frequency
        ↓
Build initial window
        ↓
Compare frequencies
        ↓
Slide window
        ↓
Add incoming character
        ↓
Remove outgoing character
        ↓
Compare again
```

**Key takeaway:** When searching for a permutation or anagram, think about character frequencies rather than character order.
