# 75. Sort Colors

> **Difficulty:** Medium  
> **Pattern:** Three Pointers · Dutch National Flag Algorithm  
> **Related Concepts:** Two Pointers, In-place Partitioning, Array Sorting  
> **Platform:** [LeetCode](https://leetcode.com/problems/sort-colors/)

---

## ⚡ 1. Quick Revision

| Concept | Remember |
|---|---|
| Goal | Sort an array containing only 0, 1 and 2 |
| Pattern | Dutch National Flag Algorithm |
| Pointers | `start`, `k`, `end` |
| `start` | Boundary for 0s |
| `k` | Current element being examined |
| `end` | Boundary for 2s |
| 0 Found | Swap with `start`, increment both |
| 1 Found | Increment `k` |
| 2 Found | Swap with `end`, decrement `end` |
| Time | O(n) |
| Auxiliary Space | O(1) |

**Core idea:** Divide the array into three sections using three pointers. Move 0s to the beginning, 2s to the end, and keep 1s in the middle.

---

## 🧠 2. Problem in Simple Words

You are given an array containing only three possible values:

- `0` represents Red.
- `1` represents White.
- `2` represents Blue.

Sort the array so that all 0s come first, followed by 1s, followed by 2s.

You must rearrange the original array without using a sorting function.

### Example 1

```text
Input:
[2, 0, 2, 1, 1, 0]

Output:
[0, 0, 1, 1, 2, 2]
```

### Example 2

```text
Input:
[2, 0, 1]

Output:
[0, 1, 2]
```

---

## 🔥 3. How to Recognize This Problem in a Placement

Look for these clues:

- The array contains only a small number of distinct values.
- Elements must be grouped according to their values.
- Sorting is required without using a sorting function.
- The problem asks for an in-place solution.
- The values belong to a fixed set of categories.

### Recognition Trigger

> **Three distinct categories + in-place partitioning + one-pass requirement → Think Dutch National Flag Algorithm.**

### Which approach should you consider?

| Requirement | Approach |
|---|---|
| Sort normally | Sorting algorithm |
| Only three possible values | Counting Sort |
| In-place, O(1) auxiliary space | Three Pointers / Dutch National Flag |
| Preserve original relative order | Stable partitioning with extra space |

The important observation is that we don't actually need to compare every element with every other element. We only need to place each category in its correct section.

---

## 🧩 4. How to Think / Derive the Solution

### Step 1: Identify the Three Groups

We need the final array to look like:

```text
[ 0  0  0 | 1  1  1 | 2  2  2 ]
```

Instead of sorting the entire array, divide it into three sections.

### Step 2: Can We Use Two Pointers?

We can use:
- One pointer to place 0s at the beginning.
- Another pointer to place 2s at the end.

But what about 1s?

They naturally belong between those two sections.

We need one more pointer to examine the current element.

### Step 3: Introduce Three Pointers

```java
int start = 0;
int k = 0;
int end = nums.length - 1;
```

Each pointer has a different responsibility.

| Pointer | Responsibility |
|---|---|
| `start` | Next position where a 0 should be placed |
| `k` | Current element to examine |
| `end` | Next position where a 2 should be placed |

### Step 4: Maintain Four Sections

This is the most important concept.

```text
       Processed       Unknown       Processed
       0s      1s      ? ? ? ?       2s
      ┌───────┬───────┬───────────┬───────┐
      │  0 0  │  1 1  │  ? ? ? ?  │  2 2  │
      └───────┴───────┴───────────┴───────┘
              ↑       ↑           ↑
            start     k          end
```

The invariant is:

```text
[0, start-1]  → All 0s
[start, k-1]  → All 1s
[k, end]      → Unknown elements
[end+1, n-1]  → All 2s
```

Our job is to process the unknown section until:

```text
k > end
```

At that point, the entire array is sorted.

### Step 5: Handle Each Possible Value

**Case 1: Current element is 0**

```java
if(nums[k] == 0)
```

A 0 belongs at the beginning.

Swap `nums[k]` with `nums[start]`.

```text
Before:
[1, 0, 2]

After:
[0, 1, 2]
```

Move both pointers:

```java
start++;
k++;
```

Why both?

- The 0 is now in its correct position.
- The element exchanged from `start` is already in the processed 1s section.
- Therefore, the current position is also processed.

**Case 2: Current element is 1**

```java
else if(nums[k] == 2)
```

For a 1, simply move forward because it belongs in the middle section.

```java
k++;
```

No swapping is necessary.

**Case 3: Current element is 2**

```java
else if(nums[k] == 2)
```

A 2 belongs at the end.

Swap `nums[k]` with `nums[end]`.

```text
Before:
[1, 2, 0]

After:
[1, 0, 2]
```

Then:

```java
end--;
```

**Important: Do NOT increment `k` here!**

Why?

The element coming from the right side into position `k` has not been examined yet. It could be 0, 1 or 2.

We must process that element before moving forward.

---

## 📊 5. Visual Explanation / Dry Run

Consider:

```text
nums = [2, 0, 2, 1, 1, 0]
```

Initially:

```text
start = 0
k = 0
end = 5
```

### Initial State

```text
[2, 0, 2, 1, 1, 0]
 ↑                 ↑
 start, k          end
```

### Iteration 1: nums[k] = 2

Swap `nums[k]` with `nums[end]`.

```text
[0, 0, 2, 1, 1, 2]
 ↑              ↑
 start, k       end
```

Decrement `end`.

```text
start = 0
k = 0
end = 4
```

Notice that `k` remains 0.

### Iteration 2: nums[k] = 0

Swap with `nums[start]`.

```text
[0, 0, 2, 1, 1, 2]
    ↑          ↑
  start        end
  k
```

Increment both `start` and `k`.

```text
start = 1
k = 1
end = 4
```

### Iteration 3: nums[k] = 0

Swap with `nums[start]`.

```text
[0, 0, 2, 1, 1, 2]
       ↑       ↑
    start      end
    k
```

Increment both.

```text
start = 2
k = 2
end = 4
```

### Iteration 4: nums[k] = 2

Swap with `nums[end]`.

```text
[0, 0, 1, 1, 2, 2]
       ↑    ↑
       k   end
```

Decrement `end`, but don't increment `k`.

```text
start = 2
k = 2
end = 3
```

### Iteration 5: nums[k] = 1

A 1 is already in the correct middle section.

Increment `k`.

```text
start = 2
k = 3
end = 3
```

### Iteration 6: nums[k] = 1

Again, increment `k`.

```text
start = 2
k = 4
end = 3
```

Now:

```text
k > end
```

The algorithm terminates.

### Final Output

```text
[0, 0, 1, 1, 2, 2]
```

---

## 🔁 6. Algorithm

1. Initialize `start = 0`.
2. Initialize `k = 0`.
3. Initialize `end = nums.length - 1`.
4. Continue while `k <= end`.
5. If `nums[k] == 0`:
   - Swap `nums[k]` and `nums[start]`.
   - Increment `start`.
   - Increment `k`.
6. If `nums[k] == 1`:
   - Increment `k`.
7. If `nums[k] == 2`:
   - Swap `nums[k]` and `nums[end]`.
   - Decrement `end`.
   - Do not increment `k`.
8. Stop when `k > end`.

---

## 💻 7. My Java Solution

```java
class Solution {
    public void sortColors(int[] nums) {
        int start = 0;
        int end = nums.length-1;
        int k = 0, temp = 0;

        while(k<=end){
            if(nums[k]==0){
                temp = nums[k];
                nums[k] = nums[start];
                nums[start] = temp;
                start++;
                k++;
            }
            else if(nums[k]==2){
                temp = nums[k];
                nums[k] = nums[end];
                nums[end] = temp;
                end--;
            }
            else
                k++;
        }
    }
}
```

<badge color="success">Correct — Optimal Approach</badge>

Your implementation uses the Dutch National Flag Algorithm and satisfies the follow-up requirement:

- One-pass traversal.
- In-place sorting.
- Constant auxiliary space.
- No library sorting function.

---

## 🔍 8. Code Explanation

### 1. Initialize Pointers

```java
int start = 0;
int end = nums.length-1;
int k = 0;
```

- `start` identifies the next position for a 0.
- `end` identifies the next position for a 2.
- `k` examines the unknown section.

### 2. Loop Condition

```java
while(k <= end)
```

Continue until all unknown elements are processed.

When `k > end`, there are no unknown elements remaining.

### 3. When the Current Element Is 0

```java
if(nums[k] == 0){
    temp = nums[k];
    nums[k] = nums[start];
    nums[start] = temp;
    start++;
    k++;
}
```

Swap the current 0 into the beginning section.

Both `start` and `k` move forward.

### 4. When the Current Element Is 2

```java
else if(nums[k] == 2){
    temp = nums[k];
    nums[k] = nums[end];
    nums[end] = temp;
    end--;
}
```

Move the 2 to the end.

Only `end` moves backward.

The current position must be examined again because the swapped element is unknown.

### 5. When the Current Element Is 1

```java
else
    k++;
```

A 1 already belongs in the middle section, so simply move forward.

---

## 🧠 9. Pattern Connection

This problem is an important variation of Array Partitioning.

```text
Array Partitioning
        ↓
Three Categories
        ↓
Two-Pointer Partitioning
        ↓
Three-Pointer Partitioning
        ↓
Dutch National Flag Algorithm
```

### Connection with 2161. Partition Array According to Given Pivot

You have already solved [2161. Partition Array According to Given Pivot](https://leetcode.com/problems/partition-array-according-to-given-pivot/).

Both problems divide an array into three groups, but there is an important difference:

| Feature | 2161. Partition Array According to Given Pivot | 75. Sort Colors |
|---|---|---|
| Groups | Less, Equal, Greater | 0, 1, 2 |
| Relative order | Must be preserved | Not required |
| Auxiliary space | O(n) | O(1) |
| Technique | Stable Partitioning | Dutch National Flag |
| Traversal | Two directions | One direction with three pointers |

**Important lesson:** When relative order is not required, swapping elements in-place can save O(n) extra space.

---

## ⚔️ 10. Similar Problems / Variations

| Problem | Difference |
|---|---|
| [2161. Partition Array According to Given Pivot](https://leetcode.com/problems/partition-array-according-to-given-pivot/) | Partitions into three groups while preserving relative order |
| [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) | Separates even and odd elements |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Moves zeros to the end while preserving the order of non-zero elements |
| [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Uses two pointers to rearrange elements in-place |

---

## 🚨 11. Common Mistakes

### 1. Incrementing `k` After Swapping a 2

Incorrect:

```java
nums[k] = nums[end];
end--;
k++;
```

Why incorrect?

The incoming element from the right side has not been examined.

It could be a 0 that must be moved to the beginning.

Correct:

```java
nums[k] = nums[end];
end--;
```

Keep `k` at the same position.

### 2. Forgetting to Increment Both Pointers When Swapping a 0

After moving a 0 to the beginning, both `start` and `k` must move forward.

### 3. Swapping When the Current Element Is 1

A 1 already belongs to the middle section.

No swap is required.

### 4. Incorrect Loop Condition

Correct:

```java
while(k <= end)
```

When `k == end`, one unknown element is still left to process.

### 5. Assuming Relative Order Must Be Maintained

Unlike problem 2161, this problem does not require stable ordering.

Swapping is allowed.

### 6. Using Sorting Instead of Partitioning

Using `Arrays.sort()` would violate the problem requirement and miss the intended one-pass technique.

---

## ⏱️ 12. Complexity Analysis

### Time Complexity: O(n)

Every iteration processes at least one element:

- If the element is 0, `k` increases.
- If the element is 1, `k` increases.
- If the element is 2, `end` decreases.

Both `k` and `end` move only in one direction.

Therefore, the total number of iterations is at most proportional to `n`.

```text
Time = O(n)
```

### Auxiliary Space Complexity: O(1)

The solution only uses three pointers and one temporary variable.

It modifies the original array directly.

```text
Space = O(1)
```

---

## 🎯 13. Placement-Level Takeaway

### ⭐ If you see this in a placement round...

```text
Array contains only three categories
                 ↓
Need to partition in-place
                 ↓
Relative order NOT required
                 ↓
Use Dutch National Flag Algorithm
                 ↓
Initialize start, k, end
                 ↓
0 → Swap with start → start++, k++
1 → Move k forward
2 → Swap with end → end--
                     (Don't move k)
                 ↓
Stop when k > end
```

### What should you explain in an interview?

1. Since there are only three possible values, we can partition instead of using a general sorting algorithm.
2. Use three pointers to maintain the boundaries of the three groups.
3. Every iteration reduces the unknown section.
4. When swapping a 2, the incoming element must be checked again.
5. Each iteration processes at least one unknown position, so the time complexity is O(n).
6. No additional array is required, so auxiliary space is O(1).

---

## ⚡ 14. Final 30-Second Cheat Sheet

```text
╔══════════════════════════════════════════╗
║              QUICK REVISION              ║
╠══════════════════════════════════════════╣
║ Pattern: Dutch National Flag             ║
║ Pointers: start, k, end                  ║
║ start: Boundary for 0s                   ║
║ k: Current element                       ║
║ end: Boundary for 2s                     ║
║ 0 → Swap start, start++, k++             ║
║ 1 → k++                                  ║
║ 2 → Swap end, end--                      ║
║ Important: Don't increment k for 2       ║
║ Stop: k > end                             ║
║ Time: O(n)                               ║
║ Space: O(1)                              ║
╚══════════════════════════════════════════╝
```

> **⭐ One sentence to remember:** Maintain three sections using `start`, `k`, and `end`; process 0s and 1s by moving forward, but recheck the current position after swapping a 2.

---

## 👨‍💻 Author

**Nijoy P Jose**

This solution is part of my **Data Structures & Algorithms** placement preparation repository, where I document problem-solving patterns, interview techniques, and Java implementations to strengthen my coding skills.
