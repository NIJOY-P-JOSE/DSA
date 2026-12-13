# 2161. Partition Array According to Given Pivot

> **Difficulty:** Medium  
> **Pattern:** Two Pointers + Stable Partitioning  
> **Related Concepts:** Array Traversal, Auxiliary Array, In-place vs Out-of-place Algorithms  
> **Platform:** [LeetCode](https://leetcode.com/problems/partition-array-according-to-given-pivot/)

---

## ⚡ 1. Quick Revision

| Concept | Remember |
|---|---|
| Goal | Arrange elements around a pivot |
| Pattern | Two Pointers + Stable Partition |
| Data Structure | Auxiliary Array |
| Left Pointer | `start` – next position for elements smaller than pivot |
| Right Pointer | `end` – next position for elements greater than pivot |
| Traversal | `i` moves left to right; `j` moves right to left |
| Equal Elements | Fill remaining positions with pivot |
| Time | O(n) |
| Auxiliary Space | O(n) |

**Core idea:** Scan the original array from both directions. Place smaller elements from the left and greater elements from the right into their correct positions in a new array. Fill the remaining positions with the pivot.

---

## 🧠 2. Problem in Simple Words

You are given an array and a pivot value.

Rearrange the array into three sections:

1. Elements smaller than the pivot.
2. Elements equal to the pivot.
3. Elements greater than the pivot.

There is one important condition: **The original relative order of smaller elements and greater elements must be maintained.**

### Example

```text
Input:
nums = [9, 12, 5, 10, 14, 3, 10]
pivot = 10

Output:
[9, 5, 3, 10, 10, 12, 14]
```

Original groups:

```text
Smaller: [9, 5, 3]
Equal:   [10, 10]
Greater: [12, 14]
```

Final array:

```text
[9, 5, 3] + [10, 10] + [12, 14]
```

Notice that the relative order within the smaller and greater groups is unchanged.

---

## 🔥 3. How to Recognize This Problem in a Placement

Look for these clues:

- Rearrange an array according to a pivot or condition.
- Elements must be divided into multiple groups.
- The relative order of elements must be maintained.
- Elements must be placed before or after a particular value.

### Recognition Trigger

> **Partition into groups + preserve relative order → Think Stable Partitioning.**

### Which pattern should you choose?

| Problem Requirement | Think About |
|---|---|
| Partition elements around a pivot | Two Pointers / Partitioning |
| Preserve relative order | Stable Partition |
| Sort elements into three categories, order not important | Dutch National Flag |
| Find elements from both ends | Opposite-direction Two Pointers |

**Important:** This is not a Sliding Window problem because we are not maintaining a moving contiguous range. We are rearranging elements into different sections.

---

## 🧩 4. How to Think / Derive the Solution

### Step 1: Identify the Three Groups

Every element belongs to one of these categories:

```text
nums[i] < pivot
nums[i] = pivot
nums[i] > pivot
```

We need to create three separate sections.

### Step 2: Understand the Relative Order Requirement

Consider:

```text
nums = [9, 12, 5, 10, 14, 3, 10]
pivot = 10
```

Smaller elements appear in this order:

```text
9 → 5 → 3
```

Greater elements appear in this order:

```text
12 → 14
```

We must preserve both sequences.

This means simply swapping elements around a pivot could be dangerous because swapping may change their original order.

### Step 3: Use an Auxiliary Array

Create another array of the same size.

```java
int[] ans = new int[nums.length];
```

Now we can place elements directly in their final positions without disturbing the original array.

### Step 4: Use Two Pointers from Opposite Directions

Use four pointers:

| Pointer | Purpose |
|---|---|
| `i` | Traverse original array from left to right |
| `j` | Traverse original array from right to left |
| `start` | Next available position from the left |
| `end` | Next available position from the right |

The important idea:

- When `nums[i] < pivot`, place it at `ans[start]`.
- When `nums[j] > pivot`, place it at `ans[end]`.

### Step 5: Why Traverse in Opposite Directions?

This is the key observation.

**For smaller elements:**

Traverse from left to right.

```text
Original: [9, 12, 5, 10, 14, 3]

Smaller elements encountered:
9 → 5 → 3
```

Place them from left to right:

```text
ans = [9, 5, 3, _, _, _]
```

Their order is preserved.

**For greater elements:**

Traverse from right to left.

```text
Original: [9, 12, 5, 10, 14, 3]

Greater elements encountered:
14 → 12
```

Place them from right to left:

```text
ans = [_, _, _, _, 12, 14]
```

Their final left-to-right order is still:

```text
12 → 14
```

This is how both groups maintain their original relative order.

### Step 6: Fill the Remaining Positions

After placing smaller and greater elements, the remaining positions belong to elements equal to the pivot.

Fill them with `pivot`.

```java
while(start <= end) {
    ans[start] = pivot;
    start++;
}
```

The problem guarantees that the pivot exists in the original array.

---

## 📊 5. Visual Explanation

Let's dry-run your approach.

```text
nums = [9, 12, 5, 10, 14, 3, 10]
pivot = 10
```

Initial state:

```text
Original:
[9, 12, 5, 10, 14, 3, 10]

ans:
[_, _, _, _, _, _, _]

start = 0
end   = 6

i = 0
j = 6
```

### Iteration 1

```text
nums[i] = 9  < 10
nums[j] = 10 = 10
```

Place `9` at the left.

```text
ans = [9, _, _, _, _, _, _]

start = 1
end = 6
```

### Iteration 2

```text
nums[i] = 12 > 10
nums[j] = 3  < 10
```

Neither condition places an element.

### Iteration 3

```text
nums[i] = 5  < 10
nums[j] = 14 > 10
```

Place `5` from the left and `14` from the right.

```text
ans = [9, 5, _, _, _, _, 14]

start = 2
end = 5
```

### Iteration 4

```text
nums[i] = 10
nums[j] = 10
```

Both are equal to the pivot, so skip them for now.

### Iteration 5

```text
nums[i] = 14 > 10
nums[j] = 5  < 10
```

Neither condition places an element.

### Iteration 6

```text
nums[i] = 3  < 10
nums[j] = 12 > 10
```

Place `3` from the left and `12` from the right.

```text
ans = [9, 5, 3, _, _, 12, 14]

start = 3
end = 4
```

### Iteration 7

Both remaining checks involve the value `10`, so no placement is needed.

### Fill the Pivot Elements

The remaining positions are `3` and `4`.

```text
ans[3] = 10
ans[4] = 10
```

Final array:

```text
[9, 5, 3, 10, 10, 12, 14]
```

<text weight="semibold" color="success">The original order of both smaller and greater elements is preserved.</text>

---

## 🔁 6. Algorithm

1. Initialize `start = 0`.
2. Initialize `end = nums.length - 1`.
3. Create an auxiliary array `ans`.
4. Initialize two traversal pointers:
   - `i = 0`
   - `j = end`
5. Traverse using a single loop:
   - If `nums[i] < pivot`, place it at `ans[start]` and increment `start`.
   - If `nums[j] > pivot`, place it at `ans[end]` and decrement `end`.
   - Increment `i` and decrement `j`.
6. Fill all remaining positions from `start` through `end` with the pivot.
7. Return `ans`.

---

## 💻 7. My Java Solution

```java
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int start = 0;
        int end = nums.length-1;

        int[] ans = new int[end+1];

        for(int i = 0, j = end; i < nums.length; i++, j--)
        {
            // Place smaller elements from the left
            if(nums[i] < pivot)
            {
                ans[start] = nums[i];
                start++;
            }

            // Place greater elements from the right
            if(nums[j] > pivot)
            {
                ans[end] = nums[j];
                end--;
            }
        }

        // Fill the remaining positions with pivot
        while(start <= end)
        {
            ans[start] = pivot;
            start++;
        }

        return ans;
    }
}
```

<badge color="success">Correct — Accepted approach</badge>

Your implementation preserves the relative order of both smaller and greater elements.

---

## 🔍 8. Code Explanation

### 1. Initialize the Output Pointers

```java
int start = 0;
int end = nums.length-1;
```

- `start` points to the next available position on the left.
- `end` points to the next available position on the right.

They move towards each other as elements are placed.

### 2. Create the Auxiliary Array

```java
int[] ans = new int[end+1];
```

Stores the final rearranged array.

Its size is equal to the original array length.

### 3. Traverse from Both Directions

```java
for(int i = 0, j = end; i < nums.length; i++, j--)
```

Two traversal pointers:

- `i` moves from left to right.
- `j` moves from right to left.

Each iteration examines two positions in the original array.

### 4. Place Smaller Elements

```java
if(nums[i] < pivot)
{
    ans[start] = nums[i];
    start++;
}
```

Since `i` moves forward, smaller elements are placed in their original order from left to right.

### 5. Place Greater Elements

```java
if(nums[j] > pivot)
{
    ans[end] = nums[j];
    end--;
}
```

Since `j` moves backward, greater elements are encountered in reverse order.

They are also placed from right to left.

Therefore, their final relative order becomes the same as the original order.

### 6. Fill Equal Elements

```java
while(start <= end)
{
    ans[start] = pivot;
    start++;
}
```

All remaining positions belong to elements equal to the pivot.

This works because the problem guarantees that the pivot is present in the original array.

### 7. Return the Answer

```java
return ans;
```

The auxiliary array contains all three groups in the required order.

---

## 🧠 9. Pattern Connection

This problem belongs to the **Array Partitioning / Stable Partitioning** family.

```text
Array
  ↓
Partitioning
  ↓
Divide into Groups
  ↓
Preserve Relative Order
  ↓
Stable Partition
  ↓
Two Pointers + Auxiliary Array
```

### Why is this different from Dutch National Flag?

The [75. Sort Colors](https://leetcode.com/problems/sort-colors/) problem also divides an array into three groups.

But there is an important difference:

| Feature | 2161. Partition Array According to Given Pivot | 75. Sort Colors |
|---|---|---|
| Groups | Less, Equal, Greater | 0, 1, 2 |
| Relative order | Must be preserved | Not required |
| Typical approach | Stable partition with auxiliary array | Dutch National Flag |
| Extra space in common solution | O(n) | O(1) |

**Remember:** When relative order matters, a normal swapping-based partition may not be suitable.

---

## ⚔️ 10. Similar Problems / Variations

| Problem | Difference |
|---|---|
| [75. Sort Colors](https://leetcode.com/problems/sort-colors/) | Partitions three categories, but does not require stable ordering |
| [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) | Groups even and odd elements; relative order is not required |
| [86. Partition List](https://leetcode.com/problems/partition-list/) | Partitions a linked list around a value while preserving relative order |
| [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Uses pointers from opposite ends to place elements in their final positions |

---

## 🚨 11. Common Mistakes

### 1. Using Normal Swapping

Swapping elements based on their comparison with the pivot can change their original relative order.

For this problem, stable ordering is required.

### 2. Traversing Both Groups in the Same Direction

If greater elements are scanned from left to right but placed from the right, their order will be reversed.

**Remember:**

```text
Smaller:
Scan left → right
Place left → right

Greater:
Scan right → left
Place right → left
```

### 3. Using `else if` Instead of Two Independent Conditions

Your code correctly uses:

```java
if(nums[i] < pivot)

if(nums[j] > pivot)
```

These conditions inspect two potentially different elements, `nums[i]` and `nums[j]`.

They are not mutually exclusive checks on the same element.

### 4. Incorrect Pointer Updates

- Increment `start` only after placing a smaller element.
- Decrement `end` only after placing a greater element.
- Move `i` and `j` on every iteration.

### 5. Forgetting Equal Elements

The pivot elements are not explicitly copied during traversal.

They are placed into all remaining positions at the end.

### 6. Confusing Stability with Sorting

The problem does not ask to sort the smaller or greater elements.

For example:

```text
Original smaller elements: [9, 5, 3]

Correct: [9, 5, 3]
Wrong:   [3, 5, 9]
```

---

## ⏱️ 12. Complexity Analysis

### Time Complexity: O(n)

The loop executes `n` times.

Each iteration performs a constant number of operations:

- Check the left element.
- Check the right element.
- Place elements when conditions match.
- Update pointers.

The final pivot-filling loop processes the remaining positions, at most `n` elements.

Therefore:

```text
Time = O(n)
```

### Auxiliary Space Complexity: O(n)

We create an additional array of size `n`.

```java
int[] ans = new int[n];
```

Therefore:

```text
Space = O(n)
```

This is an efficient linear-time stable partition using an auxiliary array.

---

## 🎯 13. Placement-Level Takeaway

### ⭐ If you see this in a placement round...

```text
Problem asks to partition an array
                 ↓
Identify the different groups
                 ↓
Does relative order matter?
          /              \
        Yes               No
         ↓                 ↓
  Stable Partition     Normal Partition
         ↓                 ↓
 Auxiliary Array      Swapping / DNF
         ↓
Place smaller from left
Place greater from right
         ↓
Preserve both relative orders
         ↓
Fill remaining positions
```

### What should you explain in an interview?

1. First, divide elements into smaller, equal, and greater groups.
2. The problem requires stable ordering of smaller and greater groups.
3. Swapping-based partitioning may change their original order.
4. Use an auxiliary array with two traversal pointers and two output pointers.
5. Scan smaller elements from left to right and greater elements from right to left.
6. Fill the remaining positions with the pivot.
7. The solution runs in O(n) time with O(n) auxiliary space.

---

## ⚡ 14. Final 30-Second Cheat Sheet

```text
╔══════════════════════════════════════════╗
║              QUICK REVISION              ║
╠══════════════════════════════════════════╣
║ Pattern: Stable Partitioning             ║
║ Technique: Two Pointers + Auxiliary Array║
║ Goal: Less | Equal | Greater             ║
║ Left Scan: i → smaller elements          ║
║ Right Scan: j → greater elements         ║
║ Output Left: start                       ║
║ Output Right: end                        ║
║ Equal: Fill remaining positions          ║
║ Stability: Preserve original group order ║
║ Time: O(n)                               ║
║ Space: O(n)                              ║
╚══════════════════════════════════════════╝
```

> **⭐ One sentence to remember:** Scan smaller elements forward and greater elements backward, placing them from their respective ends to maintain stable ordering.

---

## 👨‍💻 Author

**Nijoy P Jose**

This solution is part of my **Data Structures & Algorithms** placement preparation repository, where I document problem-solving patterns, interview techniques, and Java implementations to strengthen my coding skills.
