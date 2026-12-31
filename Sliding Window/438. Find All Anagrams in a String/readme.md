# 🔤 438. Find All Anagrams in a String

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-438-orange?style=for-the-badge&logo=leetcode" />
  <img src="https://img.shields.io/badge/Difficulty-Medium-yellow?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Pattern-Fixed%20Sliding%20Window-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Language-Java-red?style=for-the-badge&logo=openjdk" />
</p>

> 🎯 **Core Pattern:** Fixed-Size Sliding Window + Character Frequency Array  
> 💡 **Main Idea:** Find every substring whose character frequencies match the given pattern string.

---

## 📌 1. Problem Statement

Given two strings `s` and `p`, return an array of all the starting indices of `p`'s anagrams in `s`.

An **anagram** is a rearrangement of characters that preserves the exact character frequencies.

### 🧪 Examples

**Example 1**

```text
Input:  s = "cbaebabacd"
        p = "abc"

Output: [0, 6]

Explanation:
"cba" at index 0 is an anagram of "abc".
"bac" at index 6 is an anagram of "abc".
```

**Example 2**

```text
Input:  s = "abab"
        p = "ab"

Output: [0, 1, 2]

Explanation:
"ab", "ba", and "ab" are all anagrams of "ab".
```

### ⚙️ Constraints

- `1 <= s.length, p.length <= 3 * 10^4`
- Both strings contain lowercase English letters only.

---

## ⚡ 2. Quick Revision

<blockquote>
  **Remember:** All anagrams of a string have the same length and character frequencies. Their order can be different.
</blockquote>

### 🧠 Approach at a Glance

| Step | Operation |
|---|---|
| 1️⃣ | Create two frequency arrays of size 26 |
| 2️⃣ | Count characters in `p` and the first window of `s` |
| 3️⃣ | Compare the initial window |
| 4️⃣ | Slide the window one position at a time |
| 5️⃣ | Add incoming and remove outgoing characters |
| 6️⃣ | Store the starting index whenever frequencies match |
| 7️⃣ | Return all matching indices |

<badge color="success">Key Insight</badge> The window size is always `p.length()`.

---

## 🔍 3. Pattern Recognition

### Why Fixed-Size Sliding Window?

The problem asks us to find every anagram of `p` inside `s`.

For example:

```text
p = "abc"
```

Some possible anagrams are:

```text
abc    acb    bac
bca    cab    cba
```

Every permutation has exactly 3 characters.

Therefore:

\[
\boxed{\text{Window Size} = p.length()}
\]

There is no need to check substrings of different lengths.

### 🚩 Recognition Triggers

Think about **Fixed-Size Sliding Window** when a problem asks you to:

- Find anagrams inside another string.
- Find permutations of a string.
- Compare character frequencies.
- Find all matching substrings of a fixed length.

---

## 💡 4. Key Observation

Two strings are anagrams if their character frequencies are identical.

Consider:

```text
p      = "abc"
window = "cba"
```

| Character | `p` | `window` |
|:---:|---:|---:|
| a | 1 | 1 |
| b | 1 | 1 |
| c | 1 | 1 |
| Other characters | 0 | 0 |

Both frequency arrays are equal.

Therefore, `"cba"` is an anagram of `"abc"`.

### 🔢 Why Frequency Arrays?

Both strings contain only lowercase English letters.

We can represent their character frequencies using an array of size 26 instead of a HashMap.

```java
int[] pFreq = new int[26];
int[] window = new int[26];
```

Character-to-index mapping:

| Character | Index |
|:---:|---:|
| a | 0 |
| b | 1 |
| c | 2 |
| ... | ... |
| z | 25 |

The conversion is:

```java
s.charAt(i) - 'a'
```

---

## 🛠️ 5. Approach — Step by Step

### 1️⃣ Initialize Variables

```java
int[] pFreq = new int[26];
int[] window = new int[26];

List<Integer> result = new ArrayList<>();

int n = p.length();
int m = s.length();
```

- `pFreq` → Frequency of characters in `p`.
- `window` → Frequency of characters in the current window of `s`.
- `result` → Stores all matching starting indices.
- `n` → Length of `p`.
- `m` → Length of `s`.

### 2️⃣ Handle Length Condition

```java
if(n > m)
    return result;
```

If `p` is longer than `s`, it is impossible to find an anagram.

Return an empty list.

### 3️⃣ Build Frequency Arrays

```java
for(int i = 0; i < n; i++){
    pFreq[p.charAt(i) - 'a']++;
    window[s.charAt(i) - 'a']++;
}
```

This single loop performs two operations:

- Counts the character frequencies of `p`.
- Builds the first window of `s`.

For example:

```text
s = "cbaebabacd"
p = "abc"

Initial window = "cba"
```

### 4️⃣ Check the Initial Window

```java
if(Arrays.equals(pFreq, window)){
    result.add(0);
}
```

`Arrays.equals()` compares the contents of both arrays.

If they match, the initial window is an anagram of `p`.

Its starting index is `0`.

### 5️⃣ Slide the Window

```java
for(int right = n; right < m; right++){

    // Add incoming character
    window[s.charAt(right) - 'a']++;

    // Remove outgoing character
    window[s.charAt(right - n) - 'a']--;

    if(Arrays.equals(pFreq, window)){
        result.add(right - n + 1);
    }
}
```

This is the most important part of the solution.

**➕ Add the incoming character**

```java
window[s.charAt(right) - 'a']++;
```

The character at index `right` enters the window. Increase its frequency.

**➖ Remove the outgoing character**

```java
window[s.charAt(right - n) - 'a']--;
```

The character at index `right - n` leaves the window. Decrease its frequency.

**✅ Check for an anagram**

```java
if(Arrays.equals(pFreq, window)){
    result.add(right - n + 1);
}
```

If both frequency arrays match, store the starting index.

### 6️⃣ Return the Result

```java
return result;
```

Unlike LeetCode 567, we must not stop after finding the first match.

Continue checking every possible window.

---

## 👀 6. Visual Dry Run

Let's understand the window movement using:

```text
s = "cbaebabacd"
p = "abc"
```

Window size = `3`

### 🔄 Window Movement

```text
Index:  0 1 2 3 4 5 6 7 8 9
        c b a e b a b a c d
        └─────┘
          cba
```

The first window is `"cba"`.

It matches `"abc"`.

<badge color="success">Match found</badge> Starting index = `0`

Now the window moves one position:

```text
c b a e b a b a c d
  └─────┘
    bae
```

- Incoming character: `e`
- Outgoing character: `c`
- New window: `bae`
- Result: No match.

The process continues:

| 🔢 Window | Starting Index | Result |
|---|---:|---|
| `cba` | 0 | ✅ Match |
| `bae` | 1 | ❌ |
| `aeb` | 2 | ❌ |
| `eba` | 3 | ❌ |
| `bab` | 4 | ❌ |
| `aba` | 5 | ❌ |
| `bac` | 6 | ✅ Match |
| `acd` | 7 | ❌ |

### 🎯 Final Result

```text
[0, 6]
```

### 🧩 Why Does the Window Size Stay Constant?

Each movement performs two operations:

```text
      Remove one character
               ↓
[c][b][a]  →  [b][a][e]
                  ↑
          Add one character
```

One character enters, and one character leaves.

Therefore, the window always has exactly `n` characters.

---

## 💻 7. Java Implementation

### ✅ My Solution

```java
import java.util.*;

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

---

## 🎯 8. Understanding the Index Calculations

Three expressions are especially important.

### ➕ Incoming Character

```java
s.charAt(right)
```

The character at `right` enters the window.

### ➖ Outgoing Character

```java
s.charAt(right - n)
```

The current window has length `n`. When a new character enters, the character at `right - n` leaves.

### 📍 Starting Index

```java
right - n + 1
```

The current window ends at `right` and has length `n`.

Therefore:

\[
\boxed{\text{Starting Index} = \text{Right} - \text{Window Size} + 1}
\]

Example:

```text
right = 8
n = 3

Starting Index = 8 - 3 + 1
               = 6
```

The current window starts at index `6`.

---

## ⏱️ 9. Complexity Analysis

Let:

- `m` = length of `s`.
- `n` = length of `p`.

| Operation | Time Complexity |
|---|---|
| Build frequency arrays | O(n) |
| Create initial window | O(n) |
| Slide through `s` | O(m × 26) |
| Compare frequency arrays | O(26) per window |

Because the alphabet has a fixed size of 26, frequency comparison takes constant time.

<grid columns={2} gap={2}>
  <grid-item>
    <box border radius="lg" padding={3} gap={1}>
      <text color="secondary" size="xs" weight="semibold">TIME COMPLEXITY</text>
      <title size="2xl" color="success">O(m)</title>
      <caption>Linear time</caption>
    </box>
  </grid-item>
  <grid-item>
    <box border radius="lg" padding={3} gap={1}>
      <text color="secondary" size="xs" weight="semibold">AUXILIARY SPACE</text>
      <title size="2xl" color="success">O(1)</title>
      <caption>Two fixed-size arrays</caption>
    </box>
  </grid-item>
</grid>

**Note:** The result list requires O(k) additional space, where `k` is the number of matching indices. This output space is excluded from auxiliary space complexity.

---

## ⚠️ 10. Common Mistakes

| Mistake | Correct Approach |
|---|---|
| Using a variable-size window | Use a fixed-size window of `p.length()` |
| Forgetting the initial window | Check index `0` before sliding |
| Not removing the outgoing character | Decrease its frequency |
| Using `right` as the answer index | Use `right - n + 1` |
| Returning after the first match | Collect all matching indices |
| Checking only character presence | Compare character frequencies |

---

## 🔗 11. Related Problems

| Problem | Pattern |
|---|---|
| [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Fixed-Size Sliding Window + Frequency Array |
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Variable-Size Sliding Window |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Variable-Size Sliding Window |
| [1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum
