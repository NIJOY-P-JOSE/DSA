# 443. String Compression

> **Difficulty:** Medium  
> **Pattern:** Two Pointers · In-place Array Modification  
> **Related Concepts:** String, Array Traversal, Run-Length Encoding, Read/Write Pointers  
> **Platform:** [LeetCode](https://leetcode.com/problems/string-compression/)

---

## ⚡ 1. Quick Revision

| Concept | Remember |
|---|---|
| Goal | Compress consecutive repeating characters |
| Pattern | Two Pointers |
| Technique | Read & Write Pointers |
| `read` | Traverses the original character array |
| `write` | Writes compressed characters |
| `current` | Character of the current group |
| `count` | Number of consecutive occurrences |
| Count = 1 | Write only the character |
| Count > 1 | Write character followed by count |
| Multi-digit Count | Write each digit separately |
| Time | O(n) |
| Auxiliary Space | O(1) under given constraints |

**Core idea:** Use one pointer to read groups of consecutive characters and another pointer to overwrite the input array with the compressed result.

---

## 🧠 2. Problem in Simple Words

You are given a character array.

Compress consecutive repeating characters using the following rules:

1. If a character occurs once, keep only the character.
2. If it occurs multiple times consecutively, write the character followed by its count.
3. Store the result in the original array.
4. Return the length of the compressed result.

### Example 1

```text
Input:
['a','a','b','b','c','c','c']

Groups:
aa → a2
bb → b2
ccc → c3

Output:
['a','2','b','2','c','3']

Return: 6
```

### Example 2

```text
Input:
['a']

Output:
['a']

Return: 1
```

### Example 3 — Important Multi-digit Count

```text
Input:
['a','b','b','b','b','b','b','b','b','b','b','b','b']

Groups:
a           → a
bbbbbbbbbbbb → b12

Output:
['a','b','1','2']

Return: 4
```

Notice that the count `12` must be written as two separate characters: `'1'` and `'2'`.

---

## 🔥 3. How to Recognize This Problem in a Placement

Look for these clues:

- Modify an array in-place.
- Read elements and write the processed result into the same array.
- Remove redundant elements or compress repeated values.
- Preserve the order of the remaining information.
- The result can be shorter than the original input.

### Recognition Trigger

> **In-place array modification + read input while writing a shorter result → Think Read & Write Pointers.**

### Which approach should you consider?

| Problem Requirement | Think About |
|---|---|
| Read array and overwrite it | Read/Write Pointers |
| Remove unwanted elements | Two Pointers |
| Compress consecutive duplicates | Group Counting + Two Pointers |
| Count consecutive occurrences | Run-Length Encoding |
| Create a new transformed array | Auxiliary Array |

**Important:** This problem is not about counting the total frequency of each character. You must count only consecutive occurrences.

For example:

```text
aabbbaa
```

The groups are:

```text
aa → a2
bbb → b3
aa → a2
```

The two groups of `a` must remain separate.

---

## 🧩 4. How to Think / Derive the Solution

### Step 1: Identify the Repeated Groups

Consider:

```text
chars = ['a','a','b','b','c','c','c']
```

Instead of processing each character separately, identify consecutive groups:

```text
aa | bb | ccc
```

Each group can be compressed independently.

### Step 2: How Do We Count Consecutive Characters?

We need to traverse until the current character changes.

For example:

```text
a a b b c c c
↑ ↑
```

The first group contains two `a` characters.

Then we move to the next group.

We can use:

```java
while(read < chars.length && chars[read] == current)
```

This loop processes one complete group.

### Step 3: Why Use Two Pointers?

We need two separate responsibilities:

**Read Pointer**

- Traverses the original array.
- Identifies consecutive character groups.
- Counts how many times each character repeats.

**Write Pointer**

- Writes the compressed result.
- Moves forward only when a character needs to be written.

```text
Original Array:
[a, a, b, b, c, c, c]
 ↑
read

Compressed Output:
[a, 2, b, 2, c, 3]
                  ↑
                write
```

The important observation is that we can overwrite the input array because compressed output never needs more space than the original array.

### Step 4: Decide What to Write

After counting a group, there are two possibilities.

**Case 1: Count = 1**

```text
Group = a
Count = 1

Write:
a
```

Do not write the count `1`.

**Case 2: Count > 1**

```text
Group = aaaa
Count = 4

Write:
a4
```

### Step 5: Handle Multi-digit Counts

Suppose:

```text
Count = 12
```

We cannot write the integer `12` as a single character.

Instead, convert it into a string:

```java
String num = String.valueOf(count);
```

Now:

```text
num = "12"
```

Write its characters individually:

```java
for(int i = 0; i < num.length(); i++){
    chars[write++] = num.charAt(i);
}
```

Result:

```text
'1', '2'
```

---

## 📊 5. Visual Explanation

Consider:

```text
chars = ['a','a','b','b','c','c','c']
```

Initially:

```text
read = 0
write = 0
```

### Group 1: 'aa'

`read` identifies two consecutive `a` characters.

```text
Current group: aa
current = 'a'
count = 2
```

Write:

```text
chars[write++] = 'a'
chars[write++] = '2'
```

Array:

```text
[a, 2, _, _, _, _, _]
       ↑
      write
```

### Group 2: 'bb'

```text
current = 'b'
count = 2
```

Write:

```text
[b, 2]
```

Array:

```text
[a, 2, b, 2, _, _, _]
             ↑
           write
```

### Group 3: 'ccc'

```text
current = 'c'
count = 3
```

Write:

```text
[c, 3]
```

Final array:

```text
[a, 2, b, 2, c, 3]
```

Final pointers:

```text
read = 7
write = 6
```

Return:

```text
6
```

### Pointer Relationship

```text
read  → Finds and counts original groups
write → Creates the compressed result
```

The `write` pointer never needs to move beyond the `read` pointer because compression does not increase the array length.

---

## 🔁 6. Algorithm

1. Initialize `read = 0` and `write = 0`.
2. Continue while `read` is less than the array length.
3. Store the current character:

   ```java
   char current = chars[read];
   ```

4. Initialize `count = 0`.
5. Count all consecutive occurrences of the current character:
   - Increment `read`.
   - Increment `count`.
6. Write the current character at `chars[write]`.
7. If `count > 1`:
   - Convert the count into a string.
   - Write each digit separately into the array.
8. Repeat for the next group.
9. Return `write`, which represents the compressed array length.

---

## 💻 7. My Java Solution

```java
class Solution {
    public int compress(char[] chars) {
        int read = 0;
        int write = 0;

        while(read < chars.length){

            // Get the current character
            char current = chars[read];

            // Count consecutive occurrences
            int count = 0;

            while(read < chars.length && current == chars[read]){
                read++;
                count++;
            }

            // Write the character
            chars[write++] = current;

            // Write the count only if greater than 1
            if(count > 1){
                String num = String.valueOf(count);

                for(int i = 0; i < num.length(); i++){
                    chars[write++] = num.charAt(i);
                }
            }
        }

        // Return the compressed length
        return write;
    }
}
```

<badge color="success">Correct — Optimal approach</badge>

Your implementation satisfies the follow-up requirements:

- Modifies the original array.
- Uses a single traversal.
- Does not use an additional output array.
- Handles multi-digit counts.
- Uses constant auxiliary storage under the given constraints.

---

## 🔍 8. Code Explanation

### 1. Initialize the Pointers

```java
int read = 0;
int write = 0;
```

| Pointer | Responsibility |
|---|---|
| `read` | Reads original characters |
| `write` | Writes compressed characters |

Both start at index `0`.

### 2. Process Until the Entire Array Is Read

```java
while(read < chars.length)
```

Continue until all character groups have been processed.

### 3. Identify the Current Character

```java
char current = chars[read];
```

Store the first character of the next group.

### 4. Count Consecutive Occurrences

```java
int count = 0;

while(read < chars.length && current == chars[read]){
    read++;
    count++;
}
```

This loop counts consecutive occurrences of `current`.

Notice that `read` moves forward inside the nested loop.

Once the character changes, the loop stops and `read` points to the first character of the next group.

### 5. Write the Character

```java
chars[write++] = current;
```

Write the character into the compressed result and move `write` forward.

### 6. Write the Count

```java
if(count > 1){
    String num = String.valueOf(count);

    for(int i = 0; i < num.length(); i++){
        chars[write++] = num.charAt(i);
    }
}
```

If the count is greater than one:

1. Convert the integer into a string.
2. Iterate through its digits.
3. Write each digit separately.

For example:

```text
count = 12

num = "12"

Write:
chars[write++] = '1'
chars[write++] = '2'
```

If the count is one, nothing extra is written.

### 7. Return the New Length

```java
return write;
```

The `write` pointer always represents the number of characters written into the compressed array.

**Remember:** The original array may still contain old characters beyond `write - 1`. Those positions are irrelevant.

---

## 🧠 9. Pattern Connection

This problem belongs to the Read & Write Pointer pattern.

```text
Two Pointers
     ↓
Read & Write Pointers
     ↓
In-place Array Modification
     ↓
Group Consecutive Elements
     ↓
Count and Compress
     ↓
443. String Compression
```

### Connection with Previously Solved Problems

| Problem | Main Concept |
|---|---|
| 27. Remove Element | Read elements and write only those that should remain |
| 26. Remove Duplicates from Sorted Array | Write unique elements in-place |
| 283. Move Zeroes | Separate elements using read/write positions |
| 75. Sort Colors | Three pointers for in-place partitioning |
| 443. String Compression | Read groups and write compressed characters |

**Important distinction:**

- `read` identifies what should be processed.
- `write` decides where the processed result should be stored.

This pattern is useful whenever the result is written back into the same array.

---

## ⚔️ 10. Similar Problems / Variations

| Problem | Difference |
|---|---|
| [27. Remove Element](https://leetcode.com/problems/remove-element/) | Removes a target value using read/write pointers |
| [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Keeps only unique elements in-place |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Moves all zeros to the end while preserving non-zero order |
| [443. String Compression](https://leetcode.com/problems/string-compression/) | Replaces consecutive groups with a character and its count |
| [String Compression II](https://leetcode.com/problems/string-compression-ii/) | Finds the minimum compressed length after deleting at most `k` characters |

---

## 🚨 11. Common Mistakes

### 1. Counting Total Frequency Instead of Consecutive Frequency

Incorrect interpretation:

```text
a b a a
```

Total frequency of `a` is 3.

But the groups are:

```text
a | b | aa
```

Correct compression:

```text
a b a 2
```

Never combine non-consecutive groups.

### 2. Forgetting to Move `read` Inside the Counting Loop

```java
while(read < chars.length && current == chars[read]){
    read++;
    count++;
}
```

If `read` is not incremented, the loop never progresses.

### 3. Writing Count = 1

Incorrect:

```text
a → a1
```

Correct:

```text
a → a
```

Only write the count when it is greater than one.

### 4. Writing Multi-digit Counts as One Character

Incorrect:

```java
chars[write++] = (char)count;
```

Correct:

```java
String num = String.valueOf(count);

for(int i = 0; i < num.length(); i++){
    chars[write++] = num.charAt(i);
}
```

### 5. Returning the Original Array Length

Incorrect:

```java
return chars.length;
```

Correct:

```java
return write;
```

The compressed result may be shorter than the original array.

### 6. Using a Separate Output Array

The problem specifically requires in-place modification.

Use the same input array with a read pointer and a write pointer.

### 7. Confusing the Two Pointers

Remember:

- `read` moves according to the original input groups.
- `write` moves according to how much compressed output is produced.

They do not necessarily move at the same speed.

---

## ⏱️ 12. Complexity Analysis

### Time Complexity: O(n)

- The outer loop processes each group.
- The inner loop counts consecutive characters.
- Every character is visited by `read` exactly once.
- The count-writing loop writes at most a small number of digits per group.

Therefore:

```text
Time = O(n)
```

### Auxiliary Space Complexity: O(1) under the given constraints

The algorithm does not create another array proportional to the input size.

It only uses:
- A few variables.
- A temporary string containing the count digits.

Since `chars.length <= 2000`, the count has at most four decimal digits. Therefore, this temporary storage is bounded by a constant for the given problem constraints.

```text
Auxiliary Space = O(1)
```

The input array itself is modified in-place.

---

## 🎯 13. Placement-Level Takeaway

### ⭐ If you see this in a placement round...

```text
Problem asks for in-place modification
               +
Result may be shorter than input
               ↓
Think Read & Write Pointers
               ↓
Read identifies the current group
               ↓
Count consecutive elements
               ↓
Write the group representation
               ↓
Move to the next group
               ↓
Return write as the new length
```

### What should you explain in an interview?

1. Repeated adjacent characters form independent groups.
2. A read pointer can identify and count each group.
3. A write pointer can overwrite the input array with the compressed representation.
4. A single character is written when count equals one.
5. Multiple occurrences require writing every digit of the count.
6. Every input character is processed once, giving O(n) time.

---

## ⚡ 14. Final 30-Second Cheat Sheet

\`\`\`text
╔══════════════════════════════════════════╗
║              QUICK REVISION              ║
╠══════════════════════════════════════════╣
║ Pattern: Read & Write Pointers           ║
║ Goal: Compress consecutive characters    ║
║ read: Traverses original array            ║
║ write: Writes compressed result           ║
║ current: Current character group          ║
║ count: Consecutive occurrences             ║
║ Count = 1: Write character only            ║
║ Count > 1: Write character + count digits  ║
║ Multi-digit: Write each digit separately   ║
║ Return: write                             ║
║ Time: O(n)                               ║
║ Space: O(1) under given constraints       ║
╚══════════════════════════════════════════╝
\`\`\`

> **⭐ One sentence to remember:** Read and count each consecutive character group, then use the write pointer to overwrite the array with its compressed representation.

---

## 👨‍💻 Author

**Nijoy P Jose**

This solution is part of my **Data Structures & Algorithms** placement preparation repository, where I document problem-solving patterns, interview techniques, and Java implementations to strengthen my coding skills.
