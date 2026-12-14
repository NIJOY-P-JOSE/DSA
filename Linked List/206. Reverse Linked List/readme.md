# 206. Reverse Linked List

> **Difficulty:** Easy  
> **Pattern:** Linked List · Three Pointers  
> **Related Concepts:** Pointer Manipulation, Iteration, Recursion, In-place Reversal  
> **Platform:** [LeetCode](https://leetcode.com/problems/reverse-linked-list/)

---

## ⚡ 1. Quick Revision

| Concept | Remember |
|---|---|
| Goal | Reverse a singly linked list |
| Pattern | Three Pointers |
| Main Pointers | `prev`, `current`, `nextNode` |
| `prev` | Previously processed node |
| `current` | Node currently being processed |
| `nextNode` | Saves the next node before reversing |
| Main Operation | `current.next = prev` |
| New Head | `prev` |
| Time | O(n) |
| Auxiliary Space | O(1) iterative |

**Core idea:** Traverse the linked list and reverse each node's `next` reference so that it points to the previous node instead of the next node.

---

## 🧠 2. Problem in Simple Words

You are given the head of a singly linked list.

Reverse the direction of all links and return the new head.

### Example 1

**Input:**

```text
1 → 2 → 3 → 4 → 5 → null
```

**Output:**

```text
5 → 4 → 3 → 2 → 1 → null
```

### Example 2

**Input:**

```text
1 → 2 → null
```

**Output:**

```text
2 → 1 → null
```

### Example 3

**Input:**

```text
null
```

**Output:**

```text
null
```

---

## 🔥 3. How to Recognize This Problem in a Placement

Look for these clues:

- The input is a singly linked list.
- You need to reverse the order of nodes.
- You need to change the direction of `next` references.
- The problem asks for an in-place solution.

### Recognition Trigger

> **Reverse a singly linked list → Think Three Pointers: Previous, Current, Next.**

### Which approach should you consider?

| Requirement | Approach |
|---|---|
| Reverse a linked list | Three-pointer technique |
| Reverse using recursion | Recursive pointer reversal |
| Reverse only a portion | Two boundaries + pointer reversal |
| Reverse nodes in groups | Iterative group reversal |
| Preserve the original list | Create a separate list (extra space) |

The standard iterative solution is preferred because it reverses the list in O(n) time and O(1) auxiliary space.

---

## 🧩 4. How to Think / Derive the Solution

### Step 1: Understand the Existing Connections

Consider:

```text
1 → 2 → 3 → 4 → null
```

Every node points to the next node.

We need to reverse all these connections:

```text
1 ← 2 ← 3 ← 4
```

The final head will be `4`.

### Step 2: Why Do We Need Three Pointers?

Suppose we are currently at node `2`.

```text
1 → 2 → 3 → 4 → null
    ↑
 current
```

We want to change:

```java
current.next = prev;
```

But before changing the connection, we must save node `3`.

Otherwise, we lose access to the remaining list.

Therefore, we need three pointers:

```java
ListNode prev = null;
ListNode current = head;
ListNode nextNode;
```

| Pointer | Purpose |
|---|---|
| `prev` | Points to the previous node |
| `current` | Points to the current node |
| `nextNode` | Temporarily saves the next node |

### Step 3: Understand the Four Operations

Every iteration follows this exact sequence:

**1. Save the next node**

```java
ListNode nextNode = current.next;
```

Save the next node before changing any connections.

**2. Reverse the current connection**

```java
current.next = prev;
```

Make the current node point to the previous node.

**3. Move previous forward**

```java
prev = current;
```

The current node becomes the previous node for the next iteration.

**4. Move current forward**

```java
current = nextNode;
```

Continue processing the remaining original list.

### The Most Important Sequence

```text
Save Next
    ↓
Reverse Link
    ↓
Move Prev
    ↓
Move Current
```

Do not change this order.

### Step 4: Why Does `prev` Become the New Head?

Initially:

```java
prev = null;
```

After processing all nodes, `current` becomes `null`.

At that point, `prev` points to the last processed node, which was originally the final node of the list.

Therefore, `prev` is the new head.

```java
return prev;
```

---

## 📊 5. Visual Explanation

### Original Linked List

![LeetCode 206 Reverse Linked List - Example 1](https://assets.leetcode.com/uploads/2021/02/19/rev1ex1.jpg)

### Another Example

![LeetCode 206 Reverse Linked List - Example 2](https://assets.leetcode.com/uploads/2021/02/19/rev2ex2.jpg)

### Step-by-Step Dry Run

Consider:

```text
head = 1 → 2 → 3 → 4 → null
```

Initially:

```text
prev = null
current = 1
```

**Iteration 1**

Save `2`:

```java
nextNode = current.next;
```

Reverse the link:

```java
current.next = prev;
```

Result:

```text
null ← 1     2 → 3 → 4
       ↑
      prev
```

Move pointers:

```text
prev = 1
current = 2
```

**Iteration 2**

Save `3`, reverse the link:

```text
null ← 1 ← 2     3 → 4
            ↑
           prev
```

Move pointers:

```text
prev = 2
current = 3
```

**Iteration 3**

Save `4`, reverse the link:

```text
null ← 1 ← 2 ← 3     4
                ↑
               prev
```

Move pointers:

```text
prev = 3
current = 4
```

**Iteration 4**

Save `null`, reverse the link:

```text
null ← 1 ← 2 ← 3 ← 4
                    ↑
                   prev
```

Move pointers:

```text
prev = 4
current = null
```

The loop terminates because `current == null`.

**Final result:**

```text
4 → 3 → 2 → 1 → null
```

### Pointer Movement Summary

| Iteration | Current | Next Node | Prev After Reversal |
|---|---:|---:|---:|
| 1 | 1 | 2 | 1 |
| 2 | 2 | 3 | 2 |
| 3 | 3 | 4 | 3 |
| 4 | 4 | null | 4 |

---

## 🔁 6. Algorithm

1. Initialize `prev = null`.
2. Initialize `current = head`.
3. Repeat while `current != null`:
   - Save `current.next` in `nextNode`.
   - Change `current.next` to `prev`.
   - Move `prev` to `current`.
   - Move `current` to `nextNode`.
4. When traversal finishes, return `prev`.

---

## 💻 7. My Java Solution — Iterative Approach

```java
class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode current = head;

        while(current != null) {
            ListNode nextNode = current.next;

            current.next = prev;

            prev = current;

            current = nextNode;
        }

        return prev;
    }
}
```

<badge color="success">Correct — Optimal iterative solution</badge>

Your solution:
- Uses the original nodes.
- Does not create another linked list.
- Reverses links in-place.
- Handles empty and single-node lists.

---

## 🔍 8. Code Explanation

### 1. Initialize the Pointers

```java
ListNode prev = null;
ListNode current = head;
```

`prev` starts as `null` because the first node of the reversed list must point to `null`.

`current` starts at the original head.

### 2. Traverse the List

```java
while(current != null)
```

Continue until all nodes have been processed.

### 3. Save the Next Node

```java
ListNode nextNode = current.next;
```

Temporarily save the next node so we don't lose access to the remaining list.

### 4. Reverse the Connection

```java
current.next = prev;
```

The current node now points backward.

This is the actual reversal operation.

### 5. Move the Previous Pointer

```java
prev = current;
```

The current node becomes the previous node.

### 6. Move the Current Pointer

```java
current = nextNode;
```

Continue to the next node in the original list.

### 7. Return the New Head

```java
return prev;
```

When `current` becomes `null`, `prev` points to the new head.

---

## 🔄 9. Follow-up: Recursive Approach

LeetCode also asks whether you can reverse the linked list recursively.

Yes. We can reverse the links while the recursive calls return.

### Java Code

```java
class Solution {
    public ListNode reverseList(ListNode head) {

        // Base case: empty list or only one node
        if(head == null || head.next == null)
            return head;

        // Reverse the remaining list
        ListNode newHead = reverseList(head.next);

        // Make the next node point back to current
        head.next.next = head;

        // Disconnect the old forward connection
        head.next = null;

        return newHead;
    }
}
```

### How to Understand Recursion

Consider:

```text
1 → 2 → 3 → null
```

The recursive calls go forward:

```text
reverseList(1)
      ↓
reverseList(2)
      ↓
reverseList(3)
      ↓
Base case reached
```

Now the calls return in reverse order.

At node `2`:

```java
head.next.next = head;
head.next = null;
```

This changes:

```text
2 → 3
```

Into:

```text
3 → 2 → null
```

Then node `1` gets connected similarly.

Final result:

```text
3 → 2 → 1 → null
```

### Iterative vs Recursive

| Feature | Iterative | Recursive |
|---|---|---|
| Technique | Three pointers | Recursive calls |
| Time | O(n) | O(n) |
| Auxiliary Space | O(1) | O(n) |
| Stack usage | No recursion stack | O(n) recursion stack |
| Practical preference | Usually preferred | Useful for recursion practice |

**Important:** The iterative implementation is more space-efficient because it does not use a recursion stack.

---

## 🧠 10. Pattern Connection

This problem establishes the foundation for linked-list pointer manipulation.

```text
Linked List
     ↓
Pointer Manipulation
     ↓
Three Pointers
     ↓
Reverse Connections
     ↓
206. Reverse Linked List
     ↓
Reverse Sublist / Reverse in Groups
```

### Connection with Previously Solved Problems

| Problem | Main Concept |
|---|---|
| 86. Partition List | Two dummy lists + tail pointers |
| 206. Reverse Linked List | Three pointers + reverse links |
| 21. Merge Two Sorted Lists | Dummy node + tail pointer |
| 92. Reverse Linked List II | Reverse only a specified section |
| 25. Reverse Nodes in k-Group | Reverse nodes in groups of size k |

The important difference between partitioning and reversing is:

- **Partitioning:** Change connections to divide nodes into groups.
- **Reversing:** Change each node's connection to point backward.

---

## 🚨 11. Common Mistakes

### 1. Not Saving the Next Node

Incorrect:

```java
current.next = prev;
current = current.next;
```

After reversing the link, `current.next` points backward. The original next node is lost.

Correct:

```java
ListNode nextNode = current.next;
current.next = prev;
current = nextNode;
```

### 2. Reversing the Link in the Wrong Order

Always save `current.next` before modifying it.

### 3. Forgetting to Move `prev`

Without:

```java
prev = current;
```

The reversed links will not be built correctly.

### 4. Forgetting to Move `current`

Without:

```java
current = nextNode;
```

The loop will never progress.

### 5. Returning `head` Instead of `prev`

The original head becomes the final tail after reversal.

Return:

```java
return prev;
```

### 6. Forgetting the Base Cases in Recursion

Recursive implementation must handle:

```java
head == null
```

and:

```java
head.next == null
```

Otherwise, it may access a null reference.

### 7. Creating Cycles in Recursive Reversal

Always set:

```java
head.next = null;
```

after making the next node point back to the current node.

---

## ⏱️ 12. Complexity Analysis

### Iterative Approach

**Time Complexity: O(n)**

Every node is visited exactly once.

```text
Time = O(n)
```

**Auxiliary Space Complexity: O(1)**

Only three pointer references are used. No additional nodes or arrays are created.

```text
Space = O(1)
```

### Recursive Approach

**Time Complexity: O(n)**

Each node creates one recursive call.

**Auxiliary Space Complexity: O(n)**

The recursive calls occupy the call stack until the base case is reached.

```text
Time = O(n)
Space = O(n)
```

---

## 🎯 13. Placement-Level Takeaway

### ⭐ If you see this in a placement round...

```text
Reverse Singly Linked List
           ↓
Need to reverse next references
           ↓
Use Three Pointers
           ↓
prev = null
current = head
           ↓
Save nextNode
           ↓
current.next = prev
           ↓
Move prev and current
           ↓
Repeat until current == null
           ↓
Return prev
```

### What should you explain in an interview?

1. A singly linked list can only move forward using `next`.
2. We need to reverse each connection.
3. Before changing a connection, save the original next node.
4. Use `prev`, `current`, and `nextNode` to safely reverse links.
5. When traversal ends, `prev` becomes the new head.
6. The iterative solution takes O(n) time and O(1) auxiliary space.

---

## ⚡ 14. Final 30-Second Cheat Sheet

```text
╔══════════════════════════════════════════╗
║              QUICK REVISION              ║
╠══════════════════════════════════════════╣
║ Pattern: Linked List + Three Pointers    ║
║ prev: Previous node                      ║
║ current: Current node                    ║
║ nextNode: Saved next node                ║
║ Step 1: nextNode = current.next           ║
║ Step 2: current.next = prev               ║
║ Step 3: prev = current                    ║
║ Step 4: current = nextNode                ║
║ Loop: current != null                     ║
║ New Head: prev                            ║
║ Iterative Time: O(n)                      ║
║ Iterative Space: O(1)                     ║
║ Recursive Space: O(n)                     ║
╚══════════════════════════════════════════╝
```

> **⭐ One sentence to remember:** Save the next node, reverse the current connection, and move both pointers forward until the original list is completely reversed.

---

## 👨‍💻 Author

**Nijoy P Jose**

This solution is part of my **Data Structures & Algorithms** placement preparation repository, where I document problem-solving patterns, interview techniques, and Java implementations to strengthen my coding skills.
