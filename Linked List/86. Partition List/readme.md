# 86. Partition List

> **Difficulty:** Medium  
> **Pattern:** Linked List · Two Pointers · Stable Partitioning  
> **Related Concepts:** Dummy Nodes, Tail Pointers, Pointer Manipulation  
> **Platform:** [LeetCode](https://leetcode.com/problems/partition-list/)

---

## ⚡ 1. Quick Revision

| Concept | Remember |
|---|---|
| Goal | Place nodes with values `< x` before nodes with values `>= x` |
| Pattern | Stable Linked List Partitioning |
| Data Structure | Singly Linked List |
| Technique | Two Dummy Nodes + Two Tail Pointers |
| First List | Values smaller than `x` |
| Second List | Values greater than or equal to `x` |
| Preserve Order | Append nodes using tail pointers |
| Connect Lists | `sTail.next = largeDummy.next` |
| Time | O(n) |
| Auxiliary Space | O(1) |

**Core idea:** Build two separate linked lists while traversing the original list. Append each existing node to the appropriate list, then connect both lists.

---

## 🧠 2. Problem in Simple Words

You are given the head of a linked list and a value `x`.

Rearrange the linked list so that:

1. All nodes with values smaller than `x` appear first.
2. All nodes with values greater than or equal to `x` appear afterward.
3. The original relative order of nodes in both groups must be preserved.

### Example 1

**Input:**

```text
head = 1 → 4 → 3 → 2 → 5 → 2
x = 3
```

**Output:**

```text
1 → 2 → 2 → 4 → 3 → 5
```

The two groups are:

```text
Smaller than 3:     1 → 2 → 2

Greater/equal to 3: 4 → 3 → 5
```

Notice that the original order is maintained within both groups.

### Example 2

```text
Input:
2 → 1
x = 2

Output:
1 → 2
```

---

## 🔥 3. How to Recognize This Problem in a Placement

Look for these clues:

- The input is a linked list.
- Nodes need to be divided into two groups based on a condition.
- The relative order of nodes must be preserved.
- Nodes need to be rearranged rather than sorted.

### Recognition Trigger

> **Linked List + Partition Around a Value + Preserve Relative Order → Think Two Dummy Lists + Tail Pointers.**

### Which approach should you choose?

| Requirement | Think About |
|---|---|
| Rearrange array around a pivot | Array Partitioning |
| Rearrange linked list around a pivot | Linked List Partitioning |
| Preserve relative order | Stable Partitioning |
| Build multiple linked lists | Dummy Nodes + Tail Pointers |
| Avoid creating new data nodes | Reuse existing nodes |

**Important:** Unlike array partitioning, linked-list partitioning can be done conveniently by changing node connections.

---

## 🧩 4. How to Think / Derive the Solution

### Step 1: Identify the Two Groups

For the condition `x = 3`:

```text
Original:
1 → 4 → 3 → 2 → 5 → 2
```

We need:

```text
Group 1: Values < 3

1 → 2 → 2

Group 2: Values >= 3

4 → 3 → 5
```

The final answer is simply:

```text
Group 1 + Group 2
```

### Step 2: Why Not Swap Nodes?

In an array, we can access elements using indexes and swap them.

In a linked list, each node is connected using a `next` reference.

Instead of swapping nodes, we can construct two separate lists by changing their connections.

### Step 3: Create Two Dummy Nodes

```java
ListNode smallDummy = new ListNode(0);
ListNode largeDummy = new ListNode(0);
```

Why use dummy nodes?

A dummy node is an extra starting node that makes it easier to construct a linked list.

We don't need special conditions for the first actual node.

The structure initially looks like:

```text
smallDummy → null

largeDummy → null
```

### Step 4: Create Two Tail Pointers

```java
ListNode sTail = smallDummy;
ListNode lTail = largeDummy;
```

Each tail pointer tracks the last node of its respective list.

| Pointer | Purpose |
|---|---|
| `smallDummy` | Starting reference for smaller list |
| `largeDummy` | Starting reference for greater/equal list |
| `sTail` | Last node of smaller list |
| `lTail` | Last node of greater/equal list |

### Step 5: Traverse the Original List

```java
while(head != null)
```

Process every node one by one.

For each node, check:

```java
if(head.val < x)
```

If true, append it to the smaller list.

Otherwise, append it to the greater/equal list.

### Step 6: How to Append a Node?

This is the most important linked-list operation.

```java
sTail.next = head;
sTail = sTail.next;
```

Two operations happen:

1. Connect the current tail to the new node.
2. Move the tail pointer to the newly added node.

Visual:

```text
Before:

smallDummy → 1 → 2 → null
                  ↑
                sTail

New node = 5
```

First:

```java
sTail.next = head;
```

```text
smallDummy → 1 → 2 → 5
                  ↑    ↑
                old   new node
                tail
```

Then:

```java
sTail = sTail.next;
```

```text
smallDummy → 1 → 2 → 5 → null
                         ↑
                       sTail
```

The same operation is used for the greater/equal list.

### Step 7: Connect the Two Lists

After processing every node:

```java
sTail.next = largeDummy.next;
```

This connects the smaller list to the beginning of the greater/equal list.

Finally:

```java
return smallDummy.next;
```

Return the actual first node, not the dummy node.

---

## 📊 5. Visual Explanation

### Original Linked List

The following diagram illustrates the required partitioning:

![LeetCode 86 Partition List: original linked list and rearranged linked list](https://assets.leetcode.com/uploads/2021/01/04/partition.jpg)

**Input:**

```text
1 → 4 → 3 → 2 → 5 → 2

x = 3
```

### Step 1: Start with Two Empty Lists

```text
Smaller list:

smallDummy → null
     ↑
   sTail


Greater/equal list:

largeDummy → null
     ↑
   lTail
```

### Step 2: Process Each Node

| Current Node | Condition | Action |
|---|---|---|
| 1 | `1 < 3` | Append to smaller list |
| 4 | `4 >= 3` | Append to greater/equal list |
| 3 | `3 >= 3` | Append to greater/equal list |
| 2 | `2 < 3` | Append to smaller list |
| 5 | `5 >= 3` | Append to greater/equal list |
| 2 | `2 < 3` | Append to smaller list |

After traversal:

**Smaller list:**

```text
smallDummy → 1 → 2 → 2 → null
```

**Greater/equal list:**

```text
largeDummy → 4 → 3 → 5 → null
```

### Step 3: Join Both Lists

```java
sTail.next = largeDummy.next;
```

Before:

```text
1 → 2 → 2 → null

4 → 3 → 5 → null
```

After:

```text
1 → 2 → 2 → 4 → 3 → 5 → null
```

### Final Output

```text
[1, 2, 2, 4, 3, 5]
```

---

## 🔁 6. Algorithm

1. Create two dummy nodes:
   - `smallDummy` for nodes with values smaller than `x`.
   - `largeDummy` for nodes with values greater than or equal to `x`.
2. Initialize two tail pointers:
   - `sTail = smallDummy`.
   - `lTail = largeDummy`.
3. Traverse the original linked list while `head != null`.
4. Save the next node:

   ```java
   ListNode nextNode = head.next;
   ```

5. Disconnect the current node:

   ```java
   head.next = null;
   ```

6. If `head.val < x`:
   - Attach it to `sTail.next`.
   - Move `sTail` forward.
7. Otherwise:
   - Attach it to `lTail.next`.
   - Move `lTail` forward.
8. Move to the saved next node.
9. Connect the smaller list to the greater/equal list.
10. Return `smallDummy.next`.

---

## 💻 7. My Java Solution

```java
class Solution {
    public ListNode partition(ListNode head, int x) {

        // Create two dummy nodes
        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        // Tail pointers for both lists
        ListNode sTail = smallDummy;
        ListNode lTail = largeDummy;

        // Traverse the original linked list
        while(head != null){

            // Save the next node before changing links
            ListNode nextNode = head.next;

            // Disconnect the current node
            head.next = null;

            // Add node to the smaller list
            if(head.val < x)
            {
                sTail.next = head;
                sTail = sTail.next;
            }
            else{
                // Add node to the greater/equal list
                lTail.next = head;
                lTail = lTail.next;
            }

            // Move to the next original node
            head = nextNode;
        }

        // Connect both lists
        sTail.next = largeDummy.next;

        // Return the actual head
        return smallDummy.next;
    }
}
```

<badge color="success">Correct — Accepted approach</badge>

Your implementation reuses the original nodes. It does not create new data nodes.

---

## 🔍 8. Code Explanation

### 1. Create Dummy Nodes

```java
ListNode smallDummy = new ListNode(0);
ListNode largeDummy = new ListNode(0);
```

Create starting nodes for the two separate linked lists.

These dummy nodes simplify insertion, especially when the first actual node is added.

### 2. Initialize Tail Pointers

```java
ListNode sTail = smallDummy;
ListNode lTail = largeDummy;
```

The tails indicate where the next node should be attached.

### 3. Save the Next Node

```java
ListNode nextNode = head.next;
```

This is very important.

We are going to change `head.next`. Therefore, save the original next reference before modifying it.

Otherwise, we could lose access to the remaining original list.

### 4. Disconnect the Current Node

```java
head.next = null;
```

Separate the current node from its old connection.

This ensures that when it is appended to another list, it does not accidentally retain an old link.

It also prevents unwanted connections or cycles when constructing the final lists.

### 5. Append to the Smaller List

```java
if(head.val < x)
{
    sTail.next = head;
    sTail = sTail.next;
}
```

If the current node is smaller than `x`, attach it to the smaller list and move its tail.

### 6. Append to the Greater/Equal List

```java
else{
    lTail.next = head;
    lTail = lTail.next;
}
```

Otherwise, attach the current node to the second list and move its tail.

### 7. Continue Traversal

```java
head = nextNode;
```

Move to the next node from the original linked list.

We use `nextNode`, not `head.next`, because the original connection was disconnected.

### 8. Connect Both Lists

```java
sTail.next = largeDummy.next;
```

Connect the end of the smaller list to the beginning of the greater/equal list.

### 9. Return the Actual Head

```java
return smallDummy.next;
```

The dummy node is not part of the required result.

The actual list starts at `smallDummy.next`.

---

## 🧠 9. Important Linked List Concepts Learned

### A. Dummy Node

A dummy node is an extra node used to simplify linked-list construction.

```java
ListNode dummy = new ListNode(0);
```

Instead of handling the first node separately, we always append after the dummy or current tail.

**Remember:** Return `dummy.next`, not `dummy`.

### B. Tail Pointer

A tail pointer tracks the last node of a linked list.

Standard append operation:

```java
tail.next = newNode;
tail = tail.next;
```

- First line: Connect the new node.
- Second line: Move the tail forward.

### C. Saving the Next Node

```java
ListNode nextNode = head.next;
```

Whenever you modify the current node's `next` reference, save the original next node first if you still need to traverse the original list.

### D. Reusing Existing Nodes

You do not need to create a new node for every element.

You can rearrange an existing linked list by changing its `next` references.

### E. Null Termination

```java
head.next = null;
```

Disconnects the current node from its previous successor.

This is important when moving nodes between lists to avoid retaining unwanted old links.

---

## 🔗 10. Pattern Connection

This problem is an extension of Stable Partitioning.

```text
Array Partitioning
       ↓
2161. Partition Array According to Given Pivot
       ↓
Understand Stable Ordering
       ↓
Linked List Partitioning
       ↓
Dummy Nodes + Tail Pointers
       ↓
86. Partition List
```

### Connection with 2161. Partition Array According to Given Pivot

| Feature | 2161. Pivot Array | 86. Partition List |
|---|---|---|
| Data Structure | Array | Linked List |
| Groups | Less, Equal, Greater | Less, Greater/Equal |
| Relative order | Preserved | Preserved |
| Technique | Auxiliary Array + Two Pointers | Two Dummy Lists + Tail Pointers |
| Time | O(n) | O(n) |
| Auxiliary Space | O(n) | O(1) |

**Important lesson:** The same partitioning idea can be implemented differently depending on the data structure.

---

## ⚔️ 11. Similar Problems / Variations

| Problem | Difference |
|---|---|
| [2161. Partition Array According to Given Pivot](https://leetcode.com/problems/partition-array-according-to-given-pivot/) | Stable partitioning using an auxiliary array |
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Changes node connections to reverse a linked list |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Uses dummy nodes and tail pointers to construct a result list |
| [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Uses dummy nodes and tail pointers to build a linked list |

---

## 🚨 12. Common Mistakes

### 1. Moving the Tail Without Connecting the Node

Incorrect:

```java
lTail = head;
lTail = lTail.next;
```

This changes the pointer instead of attaching the node to the list.

Correct:

```java
lTail.next = head;
lTail = lTail.next;
```

### 2. Forgetting to Save the Next Node

Incorrect order:

```java
head.next = null;
head = head.next;
```

After disconnecting, `head.next` is null. The remaining original list becomes inaccessible through this reference.

Correct:

```java
ListNode nextNode = head.next;
head.next = null;
head = nextNode;
```

### 3. Returning the Dummy Node

Incorrect:

```java
return smallDummy;
```

Correct:

```java
return smallDummy.next;
```

The dummy node is only a helper.

### 4. Not Disconnecting the Current Node

Without:

```java
head.next = null;
```

An appended node may retain its original connection to another node.

This can cause incorrect links or cycles when joining the two lists.

### 5. Connecting the Lists in the Wrong Order

Correct:

```java
sTail.next = largeDummy.next;
```

The smaller list must come first.

### 6. Using `>` Instead of `>=` for the Second Group

The problem specifies:

```text
First group:  val < x
Second group: val >= x
```

Therefore, the `else` branch must include values equal to `x`.

### 7. Losing Relative Order

Always append nodes to the tail rather than inserting them at the beginning.

Appending preserves the original order.

---

## ⏱️ 13. Complexity Analysis

### Time Complexity: O(n)

- Traverse the linked list once.
- Every node is processed exactly once.
- Appending a node takes O(1).
- Connecting the two lists takes O(1).

Therefore:

```text
Time = O(n)
```

### Auxiliary Space Complexity: O(1)

We use:

- Two dummy nodes.
- Two tail pointers.
- One temporary pointer.

We reuse the original linked-list nodes and do not create additional data nodes proportional to `n`.

```text
Auxiliary Space = O(1)
```

---

## 🎯 14. Placement-Level Takeaway

### ⭐ If you see this in a placement round...

```text
Linked List
     +
Partition Around a Value
     +
Preserve Relative Order
             ↓
       Stable Partition
             ↓
     Create Two Dummy Nodes
             ↓
     Maintain Two Tail Pointers
             ↓
      Traverse Original List
             ↓
   Value < x?        Value >= x?
       ↓                  ↓
 Append to small     Append to large
       ↓                  ↓
       Save and move to next original node
                       ↓
              Connect Both Lists
                       ↓
                Return smallDummy.next
```

### What should you explain in an interview?

1. We need two groups, and relative ordering must be preserved.
2. I will construct two linked lists using dummy nodes.
3. Tail pointers allow O(1) insertion at the end.
4. I will save the next node before changing the current node's connection.
5. I will disconnect each node before appending it to a new list.
6. Finally, I will connect both lists and return the first actual node.
7. The solution takes O(n) time and O(1) auxiliary space.

---

## ⚡ 15. Final 30-Second Cheat Sheet

```text
╔══════════════════════════════════════════╗
║              QUICK REVISION              ║
╠══════════════════════════════════════════╣
║ Pattern: Stable Linked List Partition    ║
║ Data Structure: Singly Linked List       ║
║ Dummy Nodes: smallDummy, largeDummy     ║
║ Tail Pointers: sTail, lTail              ║
║ Traversal: while(head != null)           ║
║ Save: nextNode = head.next               ║
║ Disconnect: head.next = null             ║
║ Append: tail.next = head                 ║
║ Move: tail = tail.next                   ║
║ Join: sTail.next = largeDummy.next       ║
║ Return: smallDummy.next                  ║
║ Time: O(n)                               ║
║ Space: O(1)                              ║
╚══════════════════════════════════════════╝
```

> **⭐ One sentence to remember:** Use two dummy-headed lists and tail pointers to partition existing nodes while preserving their order, then connect both lists.

---

## 👨‍💻 Author

**Nijoy P Jose**

This solution is part of my **Data Structures & Algorithms** placement preparation repository, where I document problem-solving patterns, interview techniques, and Java implementations to strengthen my coding skills.
