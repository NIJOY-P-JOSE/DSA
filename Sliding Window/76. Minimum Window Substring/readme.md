# 🔍 76. Minimum Window Substring

<p align="center">
  <img src="https://img.shields.io/badge/LeetCode-76-orange?style=for-the-badge&amp;logo=leetcode" alt="LeetCode 76"/>
  <img src="https://img.shields.io/badge/Difficulty-Hard-red?style=for-the-badge" alt="Hard"/>
  <img src="https://img.shields.io/badge/Language-Java-blue?style=for-the-badge&amp;logo=openjdk" alt="Java"/>
  <img src="https://img.shields.io/badge/Pattern-Variable_Sliding_Window-purple?style=for-the-badge" alt="Variable Sliding Window"/>
</p>

> 🎯 **Core Pattern:** Variable-Size Sliding Window + Frequency Array  
> 💡 **Main Idea:** Expand the window until it contains all required characters, then shrink it to find the smallest valid substring.

---

## 📌 1. Problem Statement

Given two strings `s` and `t`, find the **minimum window substring** of `s` such that every character in `t`, including duplicates, is present in the window.

Return the smallest valid substring. If no valid window exists, return an empty string `""`.

### 🧪 Examples

**Example 1**

```text
Input:
s = "ADOBECODEBANC"
t = "ABC"

Output: "BANC"

Explanation:
"BANC" contains A, B and C.
It is the smallest valid substring.
```

**Example 2**

```text
Input:
s = "a"
t = "a"

Output: "a"
```

**Example 3**

```text
Input:
s = "a"
t = "aa"

Output: ""

Explanation:
Two occurrences of 'a' are required,
but s contains only one.
```

### ⚙️ Constraints

- `1 <= s.length, t.length <= 10^5`
- `s` and `t` contain uppercase and lowercase English letters.
- The answer is unique when a valid window exists.

---

## ⚡ 2. Quick Revision

<blockquote>
  **Remember:** Expand the window while characters are missing. Once the window becomes valid, shrink it from the left while recording the smallest valid window.
</blockquote>

### 🧠 Approach at a Glance

| Step | Operation |
|---|---|
| 1️⃣ | Create a frequency array for `t` |
| 2️⃣ | Initialize `required = t.length()` |
| 3️⃣ | Expand the window using `right` |
| 4️⃣ | Decrease the required count when a needed character enters |
| 5️⃣ | When `required == 0`, the window is valid |
| 6️⃣ | Shrink the window using `left` |
| 7️⃣ | Update the minimum window |
| 8️⃣ | Return the smallest valid substring |

<badge color="success">Key Insight</badge> A window is valid when `required == 0`.

---

## 🔍 3. Pattern Recognition

### Why Variable-Size Sliding Window?

Unlike fixed-size sliding window problems, this problem does not specify a particular substring length.

We need to find the **smallest possible window** containing all characters of `t`.

Therefore, the window size must change dynamically.

### 🚩 Recognition Triggers

Think about Variable-Size Sliding Window when a problem asks you to:

- Find the minimum or maximum substring satisfying a condition.
- Find the smallest window containing required characters.
- Expand a window until a condition becomes valid.
- Shrink a valid window to optimize its size.
- Maintain character frequencies while moving two pointers.

### 🔄 How the Window Works

| Window State | Action |
|---|---|
| Invalid — missing characters | Expand using `right` |
| Valid — all required characters present | Record the result |
| Valid — trying to minimize | Shrink using `left` |
| Invalid after shrinking | Expand again |

**Core principle:**

```text
             EXPAND
                ↓
        Is the window valid?
           ↙         ↘
         NO           YES
         ↓             ↓
       Expand        Record minimum
                       ↓
                    Shrink
                       ↓
                Still valid?
                  ↙      ↘
                YES       NO
                 ↓         ↓
               Shrink    Expand
```

---

## 💡 4. Key Observation — The `required` Variable

This is the most important idea in the solution.

Consider:

```text
t = "ABC"
```

We need:

| Character | Required Frequency |
|---|---:|
| A | 1 |
| B | 1 |
| C | 1 |

Initially:

```java
int required = t.length();
```

Therefore:

```text
required = 3
```

It represents the total number of required character occurrences still missing from the current window.

**Important:** It counts character occurrences, not distinct character types.

For example:

```text
t = "AABC"

required = 4
```

We need two `A`s, one `B`, and one `C`.

### 🔢 Frequency Array

We use:

```java
int[] freq = new int[128];
```

The array stores the required character frequencies and tracks what is still missing.

Why 128?

The problem contains uppercase and lowercase English letters, which have ASCII values within the range 0–127. Uppercase and lowercase letters have different character indices.

### Understanding Frequency Values

| Frequency | Meaning |
|---|---|
| Positive | More occurrences of this character are needed |
| Zero | Exactly enough occurrences are present |
| Negative | The window contains extra occurrences |

For example:

```text
t = "ABC"
```

Initial frequency:

```text
A = 1
B = 1
C = 1
```

Suppose the window receives an `A`:

```text
A = 0
B = 1
C = 1
```

One required occurrence has been satisfied.

If another `A` enters:

```text
A = -1
B = 1
C = 1
```

The extra `A` does not reduce `required` again.

---

## 🛠️ 5. Approach — Step by Step

### 1️⃣ Initialize Variables

```java
int start = 0;
int left = 0;
int right;

int minL = Integer.MAX_VALUE;
int required = t.length();

int[] freq = new int[128];
```

| Variable | Purpose |
|---|---|
| `start` | Starting index of the best window |
| `left` | Left boundary of current window |
| `right` | Right boundary of current window |
| `minL` | Minimum valid window length |
| `required` | Number of required occurrences still missing |
| `freq` | Character frequency array |

### 2️⃣ Build the Frequency Array

```java
for(int i = 0; i < t.length(); i++)
    freq[t.charAt(i)]++;
```

This counts the required occurrences of every character in `t`.

Example:

```text
t = "ABC"

freq['A'] = 1
freq['B'] = 1
freq['C'] = 1
```

### 3️⃣ Expand the Window

```java
for(right = 0; right < s.length(); right++){

    char c = s.charAt(right);

    if(freq[c] > 0)
        required--;

    freq[c]--;
```

We move `right` forward and include the new character.

**What happens here?**

```java
if(freq[c] > 0)
    required--;
```

If the frequency is positive, this character is still needed. Therefore, we reduce `required`.

Then:

```java
freq[c]--;
```

We decrease its frequency to record that the character has entered the window.

**Why check `freq[c] > 0` before decrementing?**

Because we only want to decrease `required` when a genuinely missing occurrence is satisfied.

Extra occurrences must not reduce the missing count.

### 4️⃣ Check Whether the Window Is Valid

```java
while(required == 0){
```

When `required` becomes zero, all required character occurrences are present.

We now have a valid window.

Instead of immediately moving `right` again, we try to make the current window smaller.

### 5️⃣ Update the Minimum Window

```java
if(right - left + 1 < minL){
    minL = right - left + 1;
    start = left;
}
```

The current window length is:

```text
Window Length = right - left + 1
```

If this is smaller than the previous minimum, update:

- `minL` with the new minimum length.
- `start` with the new starting index.

### 6️⃣ Shrink the Window

```java
freq[s.charAt(left)]++;

if(freq[s.charAt(left)] > 0)
    required++;

left++;
```

We remove the leftmost character from the window.

First, restore its frequency:

```java
freq[s.charAt(left)]++;
```

Then check whether removing it creates a shortage:

```java
if(freq[s.charAt(left)] > 0)
    required++;
```

If the frequency becomes positive, the window is missing a required occurrence.

Therefore, we increase `required`.

Finally:

```java
left++;
```

Move the left boundary forward.

**Important:** The `while` loop continues shrinking only while the window remains valid.

### 7️⃣ Return the Answer

```java
if(minL == Integer.MAX_VALUE)
    return "";

return s.substring(start, start + minL);
```

If no valid window was found, return an empty string.

Otherwise, return the smallest valid substring.

---

## 👀 6. Visual Dry Run

Let's trace the solution using:

```text
s = "ADOBECODEBANC"
t = "ABC"
```

Required characters:

```text
A = 1
B = 1
C = 1

required = 3
```

### 🔵 Phase 1 — Expand Until Valid

Initially, the window is empty.

```text
s = A D O B E C O D E B A N C
    ↑
  left/right
```

As `right` moves:

| Current Window | Required | Status |
|---|---:|---|
| `A` | 2 | ❌ Invalid |
| `AD` | 2 | ❌ Invalid |
| `ADO` | 2 | ❌ Invalid |
| `ADOB` | 1 | ❌ Invalid |
| `ADOBE` | 1 | ❌ Invalid |
| `ADOBEC` | 0 | ✅ Valid |

We have found the first valid window:

```text
ADOBEC

Length = 6
start = 0
minL = 6
```

### 🟡 Phase 2 — Shrink the Window

Now move `left` forward.

```text
ADOBEC
↑
left
```

Removing `A` makes the window invalid because one required occurrence is missing.

So:

```text
required = 1
```

We stop shrinking and continue expanding.

### 🟢 Phase 3 — Find a Smaller Valid Window

Continue expanding until all required characters are present again.

At the next valid window, the substring is:

```text
ODEBANC
```

Now shrink it from the left:

| Current Window | Length | Valid? |
|---|---:|---|
| `ODEBANC` | 7 | ✅ |
| `DEBANC` | 6 | ✅ |
| `EBANC` | 5 | ✅ |
| `BANC` | 4 | ✅ |

The window becomes invalid after removing `B`.

The best window is now:

```text
BANC

Length = 4
start = 9
```

### 🎯 Final Result

<badge color="success">Minimum Window Found</badge>

```text
Input:
s = "ADOBECODEBANC"
t = "ABC"

Output:
"BANC"
```

The algorithm keeps the smallest valid window encountered during the process.

---

## 💻 7. Java Implementation

### ✅ My Solution

```java
class Solution {
    public String minWindow(String s, String t) {
        
        int start = 0;
        int left = 0;
        int right;
        int minL = Integer.MAX_VALUE;
        int required = t.length();
        int[] freq = new int[128];

        for(int i = 0; i < t.length(); i++)
            freq[t.charAt(i)]++;

        for(right = 0; right < s.length(); right++){
            char c = s.charAt(right);
            
            if(freq[c] > 0)
                required--;

            freq[c]--;

            while(required == 0){
                if(right - left + 1 < minL){
                    minL = right - left + 1;
                    start = left;
                }

                freq[s.charAt(left)]++;

                if(freq[s.charAt(left)] > 0)
                    required++;

                left++;
            }
        }

        if(minL == Integer.MAX_VALUE)
            return "";
        
        return s.substring(start, start + minL);
    }
}
```

---

## 🧩 8. Understanding the Most Important Logic

There are two frequency operations that make this algorithm work.

### ➕ When a Character Enters

```java
if(freq[c] > 0)
    required--;

freq[c]--;
```

The character is needed only when its frequency is positive.

An extra occurrence does not reduce `required`.

### ➖ When a Character Leaves

```java
freq[s.charAt(left)]++;

if(freq[s.charAt(left)] > 0)
    required++;
```

After restoring its frequency, if the frequency becomes positive, the window has lost a required occurrence.

### 🔁 Remember the Relationship

| Operation | Frequency Change | Required |
|---|---|---|
| Needed character enters | Decreases | Decreases |
| Extra character enters | Decreases | Unchanged |
| Extra character leaves | Increases | Unchanged |
| Required character leaves | Increases above zero | Increases |

This is why a single frequency array is sufficient.

---

## ⏱️ 9. Complexity Analysis

Let:

- `m` = length of `s`.
- `n` = length of `t`.

| Operation | Time Complexity |
|---|---|
| Build frequency array | O(n) |
| Expand right pointer | O(m) |
| Shrink left pointer | O(m) |
| Return substring | O(k), where k is answer length |

Each pointer moves forward at most `m` positions.

Even though there is a nested `while` loop, the algorithm is linear because `left` never moves backwards.

<grid columns={2} gap={2}>
  <grid-item>
    <box border radius="lg" padding={3} gap={1}>
      <text color="secondary" weight="semibold" size="xs">TIME COMPLEXITY</text>
      <title size="2xl" color="success">O(m + n)</title>
      <caption>Meets the follow-up requirement</caption>
    </box>
  </grid-item>
  <grid-item>
    <box border radius="lg" padding={3} gap={1}>
      <text color="secondary" weight="semibold" size="xs">AUXILIARY SPACE</text>
      <title size="2xl" color="success">O(1)</title>
      <caption>Fixed-size array of 128</caption>
    </box>
  </grid-item>
</grid>

**Note:** The returned substring requires O(k) output space, where `k` is its length. This is excluded from auxiliary space complexity.

---

## ⚠️ 10. Common Mistakes

| Mistake | Correct Approach |
|---|---|
| Counting only distinct characters | `required` tracks every occurrence, including duplicates |
| Decreasing `required` for every incoming character | Decrease it only when `freq[c] > 0` |
| Shrinking before checking validity | Shrink only when `required == 0` |
| Forgetting to restore the outgoing frequency | Increment its frequency when it leaves |
| Updating the minimum after shrinking | Record the current valid window before removing its leftmost character |
| Forgetting the empty result | Return `""` when no valid window exists |

### 🧪 Important Edge Cases

| Input | Expected Output | What It Tests |
|---|---|---|
| `s="a", t="a"` | `"a"` | Single character |
| `s="a", t="aa"` | `""` | Insufficient frequency |
| `s="ADOBECODEBANC", t="ABC"` | `"BANC"` | Normal case |
| `s="aa", t="aa"` | `"aa"` | Duplicate characters |
| `s="ab", t="b"` | `"b"` | Minimum at the end |

---

## 🔗 11. Related Sliding Window Problems

| Problem | Pattern |
|---|---|
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Variable-Size Sliding Window |
| [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Variable-Size Sliding Window + Frequency |
| [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Variable-Size Sliding Window |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Variable-Size Sliding Window |
| [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Fixed-Size Sliding Window |
| [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | Fixed-Size Sliding Window |

### 🔁 Connection with Problems 567 and 438

| Feature | 567 | 438 | 76 |
|---|---|---|---|
| Window size | Fixed | Fixed | Variable |
| Frequency tracking | Yes | Yes | Yes |
| Window movement | Slide | Slide | Expand and shrink |
| Main condition | Frequencies match | Frequencies match | Required count becomes zero |
| Result | Boolean | All indices | Minimum substring |

**The important progression:**

```text
567 → 438 → 76

Fixed window
     ↓
Find all matching windows
     ↓
Dynamic window
     ↓
Find the smallest valid window
```

---

## 🏆 12. Placement Takeaways

This problem introduces one of the most useful variable-size sliding window techniques.

After solving it, you should understand:

- ✅ How to maintain character frequencies using one array.
- ✅ How to handle duplicate character requirements.
- ✅ How to expand and shrink a window dynamically.
- ✅ How to track missing character occurrences using `required`.
- ✅ Why the `while` loop is necessary.
- ✅ How to optimize a valid window.
- ✅ Why nested loops can still achieve linear time complexity.

### 📋 Pattern Cheat Sheet

| Problem Clue | Technique |
|---|---|
| Find the minimum substring | Variable-Size Sliding Window |
| Every target character must appear | Frequency Array |
| Duplicates matter | Track total required occurrences |
| Expand until a condition is met | Right Pointer |
| Minimize a valid window | Left Pointer |
| Maintain missing character count | `required` variable |

> 💡 **Core takeaway:** Expand until the window becomes valid. Then shrink while it remains valid, recording the smallest window along the way.

---

### 🚀 Next Challenge

**LeetCode 1004 — Max Consecutive Ones III**

This is a good next problem for practising variable-size sliding windows with a simpler validity condition: keeping the number of zeroes within a given limit.
