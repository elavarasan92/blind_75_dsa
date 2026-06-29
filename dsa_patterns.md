Here's a comprehensive **README.md** file covering all the major DSA patterns from that post, with Java solutions, line-by-line comments, complexity analysis, ASCII dry runs, intuition, and interview memory tips.

---

```markdown
# 🚀 DSA Patterns You Need to Know — Complete Java Guide

> Based on the popular LeetCode discussion by Anubhav Gupta.  
> Each pattern includes: **Intuition → Template → Commented Code → Dry Run (ASCII) → TC/SC → Interview Memory Tip**

---

## 📑 Table of Contents

1. [Sliding Window](#1-sliding-window)
2. [Two Pointers](#2-two-pointers)
3. [Fast & Slow Pointers](#3-fast--slow-pointers)
4. [Merge Intervals / Overlapping Intervals](#4-merge-intervals--overlapping-intervals)
5. [Cyclic Sort](#5-cyclic-sort)
6. [In-place Reversal of Linked List](#6-in-place-reversal-of-linked-list)
7. [Modified Binary Search](#7-modified-binary-search)
8. [BFS (Breadth-First Search)](#8-bfs-breadth-first-search)
9. [DFS (Depth-First Search)](#9-dfs-depth-first-search)
10. [Two Heaps](#10-two-heaps)
11. [Top K Elements](#11-top-k-elements)
12. [K-way Merge](#12-k-way-merge)
13. [Topological Sort](#13-topological-sort)
14. [Monotonic Stack](#14-monotonic-stack)
15. [Prefix Sum](#15-prefix-sum)
16. [Backtracking](#16-backtracking)
17. [Dynamic Programming (Overview)](#17-dynamic-programming-overview)

---

## 1. Sliding Window

### 🧠 Intuition

Imagine a window of fixed/variable size sliding across an array. Instead of recalculating everything inside the window from scratch each time, you **add the new element** entering from the right and **remove the element** leaving from the left.

### 🔑 When to Use
- Subarray/substring problems with a **contiguous** constraint
- Keywords: "maximum sum of size k", "smallest subarray with sum ≥ S", "longest substring with K distinct characters"

### ☕ Java Solution — Maximum Sum Subarray of Size K

```java
public class SlidingWindow {

    /**
     * Finds the maximum sum of any contiguous subarray of size k.
     *
     * @param arr Input array of integers
     * @param k   Window size
     * @return    Maximum sum found
     */
    public static int maxSumSubarray(int[] arr, int k) {
        // Edge case: array is null or smaller than window
        if (arr == null || arr.length < k || k <= 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        int windowSum = 0; // Tracks the current window sum

        // Step 1: Compute sum of the FIRST window (indices 0..k-1)
        for (int i = 0; i < k; i++) {
            windowSum += arr[i]; // Add each element of first window
        }

        int maxSum = windowSum; // Initialize maxSum with first window

        // Step 2: Slide the window from index k to end
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i];       // Add new element entering window (right)
            windowSum -= arr[i - k];   // Remove element leaving window (left)
            maxSum = Math.max(maxSum, windowSum); // Update max if needed
        }

        return maxSum; // Return the maximum sum found
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: arr = [2, 1, 5, 1, 3, 2], k = 3

Step 1: First window
┌─────────┐
│ 2  1  5 │ 1  3  2      windowSum = 8, maxSum = 8
└─────────┘

Step 2: Slide right (i=3)
    ┌─────────┐
  2 │ 1  5  1 │ 3  2      windowSum = 8 + 1 - 2 = 7, maxSum = 8
    └─────────┘

Step 3: Slide right (i=4)
       ┌─────────┐
  2  1 │ 5  1  3 │ 2      windowSum = 7 + 3 - 1 = 9, maxSum = 9 ✓
       └─────────┘

Step 4: Slide right (i=5)
          ┌─────────┐
  2  1  5 │ 1  3  2 │    windowSum = 9 + 2 - 5 = 6, maxSum = 9
          └─────────┘

Answer: 9
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — single pass |
| **Space Complexity** | O(1) — constant extra space |

### 🧩 How to Remember for Interview

> **"Slide, Add Right, Remove Left"** — Think of a literal window on a train. 
> As the train moves, new scenery enters from the right, old scenery leaves from the left.
> You never re-examine the entire landscape.

---

## 2. Two Pointers

### 🧠 Intuition

Use two pointers moving towards each other (or in the same direction) to reduce a nested loop O(n²) to O(n). Works on **sorted** arrays or when dealing with pairs/triplets.

### 🔑 When to Use
- Pair with target sum in sorted array
- Removing duplicates in-place
- Container with most water
- Keywords: "pair", "triplet", "sorted array", "two sum"

### ☕ Java Solution — Two Sum II (Sorted Array)

```java
public class TwoPointers {

    /**
     * Finds two numbers in a SORTED array that add up to target.
     * Returns their 1-indexed positions.
     *
     * @param numbers Sorted array
     * @param target  Target sum
     * @return        Array with two 1-indexed positions
     */
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;                    // Start pointer at beginning
        int right = numbers.length - 1;  // End pointer at last element

        while (left < right) {           // Continue until pointers meet
            int currentSum = numbers[left] + numbers[right]; // Compute sum

            if (currentSum == target) {
                // Found the pair! Return 1-indexed positions
                return new int[]{left + 1, right + 1};
            } else if (currentSum < target) {
                left++;   // Sum too small → move left pointer right to increase
            } else {
                right--;  // Sum too big → move right pointer left to decrease
            }
        }

        return new int[]{-1, -1}; // No valid pair found
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: numbers = [2, 7, 11, 15], target = 9

Iteration 1:
  Index:   0    1    2    3
  Array: [ 2,   7,  11,  15 ]
           ↑L               ↑R
  sum = 2 + 15 = 17 > 9 → move R left

Iteration 2:
  Array: [ 2,   7,  11,  15 ]
           ↑L          ↑R
  sum = 2 + 11 = 13 > 9 → move R left

Iteration 3:
  Array: [ 2,   7,  11,  15 ]
           ↑L    ↑R
  sum = 2 + 7 = 9 == target ✓

Answer: [1, 2]
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — each pointer moves at most n times |
| **Space Complexity** | O(1) — only two pointers used |

### 🧩 How to Remember for Interview

> **"Squeeze from both ends"** — Like tightening a belt: if it's too loose (sum too small), 
> pull from the left. If it's too tight (sum too large), release from the right.

---

## 3. Fast & Slow Pointers

### 🧠 Intuition

Two pointers move at **different speeds**. If there's a cycle, the fast pointer will eventually "lap" the slow pointer (like a runner on a circular track). Also useful for finding the middle of a linked list.

### 🔑 When to Use
- Detect cycle in linked list
- Find middle of linked list
- Find cycle start node
- Happy number problem
- Keywords: "cycle", "loop", "middle", "circular"

### ☕ Java Solution — Linked List Cycle Detection

```java
public class FastSlowPointers {

    // Definition of a singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; next = null; }
    }

    /**
     * Detects if a linked list has a cycle using Floyd's Algorithm.
     *
     * @param head Head of the linked list
     * @return     true if cycle exists, false otherwise
     */
    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;               // Empty list or single node → no cycle
        }

        ListNode slow = head;           // Slow pointer moves 1 step at a time
        ListNode fast = head;           // Fast pointer moves 2 steps at a time

        while (fast != null && fast.next != null) {
            slow = slow.next;           // Move slow by 1
            fast = fast.next.next;      // Move fast by 2

            if (slow == fast) {         // If they meet → cycle exists!
                return true;
            }
        }

        return false; // Fast reached end → no cycle
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: 1 → 2 → 3 → 4 → 5
                ↑         │
                └─────────┘  (cycle from 5 back to 3)

Step 0: slow=1, fast=1
        S
        F
        1 → 2 → 3 → 4 → 5
                 ↑         │
                 └─────────┘

Step 1: slow=2, fast=3
            S
                F
        1 → 2 → 3 → 4 → 5

Step 2: slow=3, fast=5
                S
                          F
        1 → 2 → 3 → 4 → 5

Step 3: slow=4, fast=4   ← MEET! (fast went 5→3→4)
                     S
                     F
        1 → 2 → 3 → 4 → 5

Answer: true (cycle detected!)
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — fast pointer covers at most 2n steps |
| **Space Complexity** | O(1) — only two pointer variables |

### 🧩 How to Remember for Interview

> **"Tortoise and Hare"** — The hare (fast) runs twice as fast. On a circular track, 
> the hare will always catch the tortoise. No cycle = hare falls off the edge.

---

## 4. Merge Intervals / Overlapping Intervals

### 🧠 Intuition

Sort intervals by start time. Then iterate: if the current interval overlaps with the previous one, **merge** them by extending the end time. Otherwise, start a new group.

### 🔑 When to Use
- Merge overlapping intervals
- Insert interval
- Meeting rooms problem
- Keywords: "intervals", "overlap", "merge", "schedule", "conflict"

### ☕ Java Solution — Merge Intervals (LeetCode #56)

```java
import java.util.*;

public class MergeIntervals {

    /**
     * Merges all overlapping intervals.
     *
     * @param intervals 2D array where each sub-array is [start, end]
     * @return          Merged intervals as a 2D array
     */
    public static int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;            // 0 or 1 interval → nothing to merge
        }

        // Step 1: Sort intervals by START time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Use a list to build the merged result
        List<int[]> merged = new ArrayList<>();
        int[] currentInterval = intervals[0]; // Start with the first interval
        merged.add(currentInterval);          // Add it to result

        // Step 3: Iterate through remaining intervals
        for (int i = 1; i < intervals.length; i++) {
            int currentEnd = currentInterval[1];   // End of current merged interval
            int nextStart = intervals[i][0];       // Start of next interval
            int nextEnd = intervals[i][1];         // End of next interval

            if (nextStart <= currentEnd) {
                // OVERLAP! Extend the current interval's end
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                // NO OVERLAP → start a new interval
                currentInterval = intervals[i];
                merged.add(currentInterval);
            }
        }

        // Convert list to 2D array
        return merged.toArray(new int[merged.size()][]);
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: [[1,3], [2,6], [8,10], [15,18]]

After sorting by start: [[1,3], [2,6], [8,10], [15,18]]

Timeline visualization:
0   1   2   3   4   5   6   7   8   9  10  11 ... 15  16  17  18
    |-------|                                         [1,3]
        |-----------|                                 [2,6]
                            |-------|                  [8,10]
                                          ...  |-----------|  [15,18]

Step 1: current = [1,3]
        next = [2,6] → 2 <= 3? YES → merge → current = [1,6]
        |---------------|
        1               6

Step 2: current = [1,6]
        next = [8,10] → 8 <= 6? NO → new interval
                            |-------|
                            8      10

Step 3: current = [8,10]
        next = [15,18] → 15 <= 10? NO → new interval
                                          |-----------|
                                         15          18

Answer: [[1,6], [8,10], [15,18]]
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n log n) — dominated by sorting |
| **Space Complexity** | O(n) — for the merged result list |

### 🧩 How to Remember for Interview

> **"Sort, then Stitch"** — Sort by start time. Walk through intervals like 
> ironing a shirt: if wrinkles overlap, iron them together into one smooth section.

---

## 5. Cyclic Sort

### 🧠 Intuition

When given an array containing numbers in a **range [1, n]** or **[0, n]**, each number can be placed at its "correct" index. Swap elements until every number is at its rightful position.

### 🔑 When to Use
- Find missing number
- Find duplicate number
- Find all missing/duplicate numbers
- Keywords: "numbers in range 1 to n", "missing", "duplicate", "unsorted"

### ☕ Java Solution — Find the Missing Number

```java
public class CyclicSort {

    /**
     * Finds the missing number in array containing 0 to n (one number missing).
     *
     * @param nums Array of n distinct numbers from range [0, n]
     * @return     The missing number
     */
    public static int missingNumber(int[] nums) {
        int n = nums.length;   // Array has n elements, range is [0..n]
        int i = 0;

        // Step 1: Place each number at its correct index using cyclic sort
        while (i < n) {
            int correctIndex = nums[i]; // Number 'x' should be at index 'x'

            // If number is within bounds AND not at correct position → swap
            if (nums[i] < n && nums[i] != nums[correctIndex]) {
                // Swap nums[i] with nums[correctIndex]
                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            } else {
                i++; // Already correct or out of bounds (== n) → move forward
            }
        }

        // Step 2: The index where nums[i] != i is the missing number
        for (i = 0; i < n; i++) {
            if (nums[i] != i) {
                return i;     // This index is missing its number
            }
        }

        return n; // All indices 0..n-1 are filled → n is missing
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: nums = [3, 0, 1]    (range 0..3, missing one number)

Index:    0   1   2
Value:  [ 3,  0,  1 ]

i=0: nums[0]=3, correctIndex=3, but 3 >= n(3) → skip, i++
Index:    0   1   2
Value:  [ 3,  0,  1 ]

i=1: nums[1]=0, correctIndex=0, nums[1]≠nums[0] → SWAP
Index:    0   1   2
Value:  [ 0,  3,  1 ]

i=1: nums[1]=3, correctIndex=3, but 3 >= n(3) → skip, i++
Index:    0   1   2
Value:  [ 0,  3,  1 ]

i=2: nums[2]=1, correctIndex=1, nums[2]≠nums[1] → SWAP
Index:    0   1   2
Value:  [ 0,  1,  3 ]

i=2: nums[2]=3, correctIndex=3, but 3 >= n(3) → skip, i++

Final Array:
Index:    0   1   2
Value:  [ 0,  1,  3 ]
           ✓   ✓   ✗ (should be 2)

Answer: 2 (missing number!)
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — each element swapped at most once |
| **Space Complexity** | O(1) — in-place swaps |

### 🧩 How to Remember for Interview

> **"Everyone to their seat"** — Like assigning students to numbered seats.
> Number 3 goes to seat 3. If your seat is taken by the wrong person, swap them out.

---

## 6. In-place Reversal of Linked List

### 🧠 Intuition

Reverse pointers one by one. At each node, save the next, point current backward, then advance. Like flipping dominoes — each one points back to the previous.

### 🔑 When to Use
- Reverse entire linked list
- Reverse a sub-list (between positions m and n)
- Reverse in groups of k
- Keywords: "reverse", "linked list", "in-place"

### ☕ Java Solution — Reverse Linked List

```java
public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    /**
     * Reverses a singly linked list in-place.
     *
     * @param head Head of the original list
     * @return     New head (was the tail)
     */
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;     // Previous node (starts as null)
        ListNode current = head;  // Current node being processed

        while (current != null) {
            ListNode next = current.next; // Save next node before breaking link
            current.next = prev;          // Reverse the pointer: point backward
            prev = current;               // Move prev forward to current
            current = next;               // Move current forward to saved next
        }

        return prev; // prev is now the new head
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: 1 → 2 → 3 → 4 → null

Step 0: prev=null, curr=1
        null   1 → 2 → 3 → 4 → null
         ↑P   ↑C

Step 1: next=2, reverse 1's pointer, advance
        null ← 1    2 → 3 → 4 → null
               ↑P  ↑C

Step 2: next=3, reverse 2's pointer, advance
        null ← 1 ← 2    3 → 4 → null
                    ↑P  ↑C

Step 3: next=4, reverse 3's pointer, advance
        null ← 1 ← 2 ← 3    4 → null
                         ↑P  ↑C

Step 4: next=null, reverse 4's pointer, advance
        null ← 1 ← 2 ← 3 ← 4    null
                              ↑P  ↑C(null)

Return prev → 4 ← 3 ← 2 ← 1

Answer: 4 → 3 → 2 → 1 → null
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — visit each node once |
| **Space Complexity** | O(1) — only three pointers |

### 🧩 How to Remember for Interview

> **"Save, Flip, Move"** — Three steps at each node:
> 1. **Save** the next node  
> 2. **Flip** the arrow backward  
> 3. **Move** both pointers forward

---

## 7. Modified Binary Search

### 🧠 Intuition

Classic binary search finds a target in a sorted array. "Modified" versions handle rotated arrays, finding boundaries (first/last occurrence), or searching in infinite/unknown-size arrays.

### 🔑 When to Use
- Search in rotated sorted array
- Find first/last position of element
- Find peak element
- Search in matrix
- Keywords: "sorted", "rotated", "search", "O(log n)", "first/last occurrence"

### ☕ Java Solution — Search in Rotated Sorted Array

```java
public class ModifiedBinarySearch {

    /**
     * Searches for target in a rotated sorted array.
     * Example: [4,5,6,7,0,1,2] is [0,1,2,4,5,6,7] rotated at pivot.
     *
     * @param nums   Rotated sorted array (no duplicates)
     * @param target Value to find
     * @return       Index of target, or -1 if not found
     */
    public static int search(int[] nums, int target) {
        int left = 0;                    // Left boundary
        int right = nums.length - 1;     // Right boundary

        while (left <= right) {
            int mid = left + (right - left) / 2; // Avoid overflow

            if (nums[mid] == target) {
                return mid;              // Found target!
            }

            // Determine which half is sorted
            if (nums[left] <= nums[mid]) {
                // LEFT half is sorted [left..mid]
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;     // Target in sorted left half
                } else {
                    left = mid + 1;      // Target in right half
                }
            } else {
                // RIGHT half is sorted [mid..right]
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;      // Target in sorted right half
                } else {
                    right = mid - 1;     // Target in left half
                }
            }
        }

        return -1; // Target not found
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 0

Iteration 1:
  Index:  0   1   2   3   4   5   6
  Array: [4,  5,  6,  7,  0,  1,  2]
          ↑L          ↑M              ↑R
  mid=3, nums[3]=7 ≠ 0
  nums[left]=4 <= nums[mid]=7 → LEFT half sorted
  target=0: is 4 <= 0 < 7? NO → search RIGHT
  left = 4

Iteration 2:
  Array: [4,  5,  6,  7,  0,  1,  2]
                          ↑L  ↑M      ↑R
  mid=5, nums[5]=1 ≠ 0
  nums[left]=0 <= nums[mid]=1 → LEFT half sorted [4..5]
  target=0: is 0 <= 0 < 1? YES → search LEFT
  right = 4

Iteration 3:
  Array: [4,  5,  6,  7,  0,  1,  2]
                          ↑L
                          ↑M
                          ↑R
  mid=4, nums[4]=0 == target ✓

Answer: index 4
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(log n) — halving search space each time |
| **Space Complexity** | O(1) — constant extra space |

### 🧩 How to Remember for Interview

> **"Find the sorted half, decide which side"** — In a rotated array, one half 
> is ALWAYS sorted. Check if target lies in that sorted range. If yes, go there. If no, go to the other side.

---

## 8. BFS (Breadth-First Search)

### 🧠 Intuition

Explore level by level using a **queue**. Like ripples in a pond — explore all neighbors at distance 1, then distance 2, etc.

### 🔑 When to Use
- Level-order traversal of tree
- Shortest path in unweighted graph
- Finding connected components
- Keywords: "level by level", "shortest path", "minimum steps", "nearest"

### ☕ Java Solution — Binary Tree Level Order Traversal

```java
import java.util.*;

public class BFS {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int x) { val = x; }
    }

    /**
     * Returns level-order traversal of binary tree.
     *
     * @param root Root of binary tree
     * @return     List of lists, each inner list = one level
     */
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>(); // Final result

        if (root == null) return result; // Empty tree

        Queue<TreeNode> queue = new LinkedList<>(); // BFS queue
        queue.offer(root);                          // Start with root

        while (!queue.isEmpty()) {
            int levelSize = queue.size();           // Nodes in current level
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {  // Process all nodes at this level
                TreeNode node = queue.poll();       // Dequeue front node
                currentLevel.add(node.val);        // Add its value

                if (node.left != null) {
                    queue.offer(node.left);         // Enqueue left child
                }
                if (node.right != null) {
                    queue.offer(node.right);        // Enqueue right child
                }
            }

            result.add(currentLevel);              // Add this level to result
        }

        return result;
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input Tree:
        3
       / \
      9   20
         /  \
        15    7

Queue Processing:

Level 0: queue = [3]
  Process 3 → enqueue 9, 20
  currentLevel = [3]

Level 1: queue = [9, 20]
  Process 9 → no children
  Process 20 → enqueue 15, 7
  currentLevel = [9, 20]

Level 2: queue = [15, 7]
  Process 15 → no children
  Process 7 → no children
  currentLevel = [15, 7]

Queue empty → DONE

Answer: [[3], [9, 20], [15, 7]]
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — visit each node once |
| **Space Complexity** | O(n) — queue holds at most one level (worst: n/2) |

### 🧩 How to Remember for Interview

> **"Queue = Level by Level"** — BFS uses a queue. Before processing a level, 
> snapshot the queue size. That's how many nodes belong to the current level.

---

## 9. DFS (Depth-First Search)

### 🧠 Intuition

Go as **deep** as possible before backtracking. Like exploring a maze — follow one path until a dead end, then retrace steps.

### 🔑 When to Use
- Path finding in trees/graphs
- Tree traversals (inorder, preorder, postorder)
- Detecting cycles
- Keywords: "all paths", "path sum", "depth", "leaf", "connected"

### ☕ Java Solution — Path Sum (Root to Leaf)

```java
public class DFS {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int x) { val = x; }
    }

    /**
     * Checks if tree has a root-to-leaf path with given sum.
     *
     * @param root      Root of binary tree
     * @param targetSum Target sum to find
     * @return          true if such path exists
     */
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;                    // Null node → no path
        }

        // If leaf node, check if remaining sum equals this node's value
        if (root.left == null && root.right == null) {
            return root.val == targetSum;    // Leaf: does path sum match?
        }

        // Recurse: subtract current value from target, check both subtrees
        int remaining = targetSum - root.val;
        return hasPathSum(root.left, remaining)     // Check left subtree
            || hasPathSum(root.right, remaining);   // Check right subtree
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input Tree:        targetSum = 22
        5
       / \
      4    8
     /    / \
    11   13   4
   / \         \
  7    2        1

DFS Call Stack (following left-heavy path):

hasPathSum(5, 22) → remaining = 17
└── hasPathSum(4, 17) → remaining = 13
    └── hasPathSum(11, 13) → remaining = 2
        ├── hasPathSum(7, 2) → leaf, 7≠2 → false
        └── hasPathSum(2, 2) → leaf, 2==2 → TRUE ✓

Path found: 5 → 4 → 11 → 2 = 22 ✓
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — visit each node once in worst case |
| **Space Complexity** | O(h) — recursion stack depth = height (O(log n) balanced, O(n) skewed) |

### 🧩 How to Remember for Interview

> **"Go Deep, Subtract, Check at Leaf"** — At each node, subtract its value from target.
> When you hit a leaf, check if what remains is zero (or equals the leaf value).

---

## 10. Two Heaps

### 🧠 Intuition

Maintain a **max-heap** for the smaller half of numbers and a **min-heap** for the larger half. The median is always accessible from the tops of these heaps.

### 🔑 When to Use
- Find median from data stream
- Sliding window median
- Maximize capital / schedule problems
- Keywords: "median", "middle element", "stream", "balance"

### ☕ Java Solution — Find Median from Data Stream

```java
import java.util.*;

public class TwoHeaps {

    // Max-heap stores the SMALLER half (top = largest of smaller half)
    private PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

    // Min-heap stores the LARGER half (top = smallest of larger half)
    private PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    /**
     * Adds a number to the data structure.
     */
    public void addNum(int num) {
        maxHeap.offer(num);                      // Step 1: Add to max-heap first

        // Step 2: Balance — ensure all in maxHeap <= all in minHeap
        minHeap.offer(maxHeap.poll());           // Move max of smaller half to larger half

        // Step 3: Maintain size — maxHeap can have at most 1 more than minHeap
        if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());       // Rebalance if min-heap got too big
        }
    }

    /**
     * Returns the median of all elements added so far.
     */
    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();               // Odd count: median at max-heap top
        }
        // Even count: average of both tops
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Stream: [5, 15, 1, 3]

Add 5:
  maxHeap: [5]    minHeap: []
  Balance: maxHeap→[],  minHeap→[5]
  Rebalance: minHeap bigger → move 5 back
  maxHeap: [5]    minHeap: []
  Median = 5.0

Add 15:
  maxHeap: [5,15]→top=15  minHeap: []
  Balance: move 15 → minHeap
  maxHeap: [5]    minHeap: [15]
  Sizes equal → no rebalance
  Median = (5 + 15) / 2 = 10.0

Add 1:
  maxHeap: [5,1]→top=5    minHeap: [15]
  Balance: move 5 → minHeap
  maxHeap: [1]    minHeap: [5, 15]
  Rebalance: minHeap bigger → move 5 back
  maxHeap: [5, 1]  minHeap: [15]

  ┌─────────────┐    ┌──────────┐
  │  maxHeap    │    │ minHeap  │
  │  top → [5]  │    │ top→[15] │
  │       [1]   │    │          │
  └─────────────┘    └──────────┘
  Median = 5.0

Add 3:
  maxHeap: [5,1,3]→top=5  minHeap: [15]
  Balance: move 5 → minHeap
  maxHeap: [3, 1]   minHeap: [5, 15]
  Sizes equal → no rebalance

  ┌─────────────┐    ┌──────────┐
  │  maxHeap    │    │ minHeap  │
  │  top → [3]  │    │ top→[5]  │
  │       [1]   │    │     [15] │
  └─────────────┘    └──────────┘
  Median = (3 + 5) / 2 = 4.0
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(log n) per addNum, O(1) per findMedian |
| **Space Complexity** | O(n) — storing all numbers in heaps |

### 🧩 How to Remember for Interview

> **"Split the stream in half"** — Small numbers on the left (max-heap), big numbers 
> on the right (min-heap). The median lives at the boundary between the two halves — right at the heap tops.

---

## 11. Top K Elements

### 🧠 Intuition

Use a **min-heap of size K** to track the K largest elements efficiently. The top of the heap is always the K-th largest. Anything smaller gets evicted.

### 🔑 When to Use
- Kth largest/smallest element
- K most frequent elements
- K closest points
- Keywords: "top K", "Kth largest", "K most frequent", "K closest"

### ☕ Java Solution — Kth Largest Element

```java
import java.util.*;

public class TopKElements {

    /**
     * Finds the Kth largest element in an unsorted array.
     *
     * @param nums Array of integers
     * @param k    K value (1-indexed)
     * @return     The Kth largest element
     */
    public static int findKthLargest(int[] nums, int k) {
        // Min-heap of size k — top element = Kth largest
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);              // Add current number to heap

            if (minHeap.size() > k) {
                minHeap.poll();              // Remove smallest — keep only K largest
            }
        }

        return minHeap.peek();              // Top of heap = Kth largest
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: nums = [3, 2, 1, 5, 6, 4], k = 2  (Find 2nd largest)

Process each number (heap max size = 2):

num=3: heap=[3]           size=1 ≤ 2 → keep
num=2: heap=[2,3]         size=2 ≤ 2 → keep
num=1: heap=[1,2,3]       size=3 > 2 → poll min(1) → heap=[2,3]
num=5: heap=[2,3,5]       size=3 > 2 → poll min(2) → heap=[3,5]
num=6: heap=[3,5,6]       size=3 > 2 → poll min(3) → heap=[5,6]
num=4: heap=[4,5,6]       size=3 > 2 → poll min(4) → heap=[5,6]

Final heap:
  ┌─────┐
  │  5  │  ← top (2nd largest!)
  │  6  │
  └─────┘

Answer: 5 (2nd largest element)
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n log k) — n insertions, each O(log k) |
| **Space Complexity** | O(k) — heap stores at most k elements |

### 🧩 How to Remember for Interview

> **"Small heap, big answers"** — A min-heap of size K naturally evicts the smallest.
> What survives = the K largest. The runt of the survivors (heap top) = Kth largest.

---

## 12. K-way Merge

### 🧠 Intuition

Given K sorted lists, use a **min-heap** to always pick the globally smallest element among the K current candidates (one from each list). Like merging K lanes of traffic into one sorted lane.

### 🔑 When to Use
- Merge K sorted lists/arrays
- Kth smallest element in sorted matrix
- Smallest range covering elements from K lists
- Keywords: "K sorted", "merge", "smallest across K"

### ☕ Java Solution — Merge K Sorted Lists

```java
import java.util.*;

public class KWayMerge {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    /**
     * Merges K sorted linked lists into one sorted linked list.
     *
     * @param lists Array of K sorted linked lists
     * @return      Head of merged sorted list
     */
    public static ListNode mergeKLists(ListNode[] lists) {
        // Min-heap ordered by node value
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // Step 1: Add head of each non-null list to the heap
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);         // Add first node of each list
            }
        }

        ListNode dummy = new ListNode(0);    // Dummy head for result list
        ListNode tail = dummy;               // Tail pointer for building result

        // Step 2: Extract min, add to result, push next from same list
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();  // Get globally smallest node
            tail.next = smallest;                // Append to result
            tail = tail.next;                    // Move tail forward

            if (smallest.next != null) {
                minHeap.offer(smallest.next);    // Push next node from same list
            }
        }

        return dummy.next;                   // Return merged list (skip dummy)
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: 3 sorted lists
  List1: 1 → 4 → 5
  List2: 1 → 3 → 4
  List3: 2 → 6

Initial heap (heads): [1₁, 1₂, 2₃]   (subscript = list number)

Step 1: Poll 1₁ → result: 1 → | push 4₁
        Heap: [1₂, 2₃, 4₁]

Step 2: Poll 1₂ → result: 1→1 → | push 3₂
        Heap: [2₃, 3₂, 4₁]

Step 3: Poll 2₃ → result: 1→1→2 → | push 6₃
        Heap: [3₂, 4₁, 6₃]

Step 4: Poll 3₂ → result: 1→1→2→3 → | push 4₂
        Heap: [4₁, 4₂, 6₃]

Step 5: Poll 4₁ → result: 1→1→2→3→4 → | push 5₁
        Heap: [4₂, 5₁, 6₃]

Step 6: Poll 4₂ → result: 1→1→2→3→4→4 → | no next
        Heap: [5₁, 6₃]

Step 7: Poll 5₁ → result: ...→4→4→5 → | no next
        Heap: [6₃]

Step 8: Poll 6₃ → result: ...→5→6 → | no next
        Heap: []

Answer: 1 → 1 → 2 → 3 → 4 → 4 → 5 → 6
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(N log K) — N total elements, each heap op is O(log K) |
| **Space Complexity** | O(K) — heap holds at most K nodes |

### 🧩 How to Remember for Interview

> **"K candidates, pick the smallest"** — Always maintain exactly one candidate 
> from each list in the heap. The heap automatically tells you the global minimum. Pick it, replenish from the same list.

---

## 13. Topological Sort

### 🧠 Intuition

For a **Directed Acyclic Graph (DAG)**, topological sort gives an ordering where every node appears before all nodes it points to. Like prerequisite courses — you must take prerequisites first.

### 🔑 When to Use
- Course schedule / prerequisite problems
- Build order / task scheduling
- Detecting cycles in directed graphs
- Keywords: "prerequisites", "ordering", "dependency", "schedule", "DAG"

### ☕ Java Solution — Course Schedule II (BFS / Kahn's Algorithm)

```java
import java.util.*;

public class TopologicalSort {

    /**
     * Returns a valid course order (topological sort).
     * Returns empty array if impossible (cycle exists).
     *
     * @param numCourses        Total number of courses (0 to n-1)
     * @param prerequisites     prerequisites[i] = [course, prerequisite]
     * @return                  Valid order array, or empty if cycle
     */
    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        // Step 1: Build adjacency list and in-degree array
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];      // Track incoming edges

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());           // Initialize adjacency list
        }

        for (int[] prereq : prerequisites) {
            int course = prereq[0];                 // Course to take
            int pre = prereq[1];                    // Its prerequisite
            graph.get(pre).add(course);             // Edge: pre → course
            inDegree[course]++;                     // Course has one more prereq
        }

        // Step 2: Add all nodes with 0 in-degree to queue (no prerequisites)
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);                     // Can take this course first
            }
        }

        // Step 3: BFS — process nodes, reduce in-degrees
        int[] order = new int[numCourses];          // Result array
        int index = 0;                              // Position in result

        while (!queue.isEmpty()) {
            int current = queue.poll();             // Take a course with 0 prereqs
            order[index++] = current;              // Add to result

            for (int neighbor : graph.get(current)) {
                inDegree[neighbor]--;              // One less prereq needed
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);         // All prereqs met → ready!
                }
            }
        }

        // Step 4: If we processed all courses → valid order; else cycle exists
        return index == numCourses ? order : new int[0];
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: numCourses=4, prerequisites=[[1,0],[2,0],[3,1],[3,2]]

Graph:        In-degree:
  0 → 1        0: 0 ← (start here!)
  0 → 2        1: 1
  1 → 3        2: 1
  2 → 3        3: 2

Visual:
    0
   / \
  ↓   ↓
  1    2
   \  /
    ↓↓
     3

Step 1: queue = [0] (in-degree 0)

Step 2: Process 0 → order = [0]
  Reduce in-degree: 1→0, 2→0
  queue = [1, 2]

Step 3: Process 1 → order = [0, 1]
  Reduce in-degree: 3→1
  queue = [2]

Step 4: Process 2 → order = [0, 1, 2]
  Reduce in-degree: 3→0
  queue = [3]

Step 5: Process 3 → order = [0, 1, 2, 3]
  queue = []

index=4 == numCourses → VALID!

Answer: [0, 1, 2, 3]
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(V + E) — visit every vertex and edge once |
| **Space Complexity** | O(V + E) — adjacency list + in-degree array + queue |

### 🧩 How to Remember for Interview

> **"No prerequisites? You're first!"** — Start with courses having zero in-degree.
> Taking a course "unlocks" others by reducing their in-degree. When in-degree hits 0, that course is ready.

---

## 14. Monotonic Stack

### 🧠 Intuition

A stack that maintains a **monotonic order** (either increasing or decreasing). Used to find the "next greater/smaller" element for each position efficiently.

### 🔑 When to Use
- Next greater element
- Next smaller element
- Largest rectangle in histogram
- Stock span problem
- Keywords: "next greater", "next smaller", "span", "histogram"

### ☕ Java Solution — Next Greater Element

```java
import java.util.*;

public class MonotonicStack {

    /**
     * For each element, finds the next greater element to its right.
     * Returns -1 if no greater element exists.
     *
     * @param nums Input array
     * @return     Array of next greater elements
     */
    public static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];                    // Result array
        Arrays.fill(result, -1);                      // Default: no greater element

        Deque<Integer> stack = new ArrayDeque<>();    // Stack stores INDICES

        // Traverse from left to right
        for (int i = 0; i < n; i++) {
            // While stack not empty AND current > element at stack top
            while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
                int idx = stack.pop();               // Pop index whose NGE we found
                result[idx] = nums[i];               // Current element is its NGE
            }
            stack.push(i);                           // Push current index
        }

        return result; // Elements remaining in stack have no NGE (stay -1)
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: nums = [2, 1, 2, 4, 3]

Processing left to right, stack stores indices (showing values for clarity):

i=0, num=2: stack=[] → push 0
  Stack: [2]

i=1, num=1: 1 < 2 (stack top) → just push 1
  Stack: [2, 1]

i=2, num=2: 2 > 1 (stack top) → pop 1, result[1]=2
             2 = 2 (stack top) → NOT greater, stop
  Stack: [2, 2]    push 2
  result: [_, 2, _, _, _]

i=3, num=4: 4 > 2 (stack top) → pop, result[2]=4
             4 > 2 (stack top) → pop, result[0]=4
             stack empty → stop
  Stack: [4]    push 3
  result: [4, 2, 4, _, _]

i=4, num=3: 3 < 4 (stack top) → just push 4
  Stack: [4, 3]
  result: [4, 2, 4, _, _]

Remaining in stack: indices 3,4 → their NGE = -1

Answer: [4, 2, 4, -1, -1]

Visual:
  Index:  0   1   2   3   4
  Value:  2   1   2   4   3
  NGE:    4   2   4  -1  -1
          ↗   ↗   ↗
          └───────┘↗
              └───┘
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — each element pushed and popped at most once |
| **Space Complexity** | O(n) — stack can hold all elements in worst case |

### 🧩 How to Remember for Interview

> **"Stack of unresolved questions"** — Each element waits in the stack asking 
> "who's greater than me?" When a bigger element arrives, it answers all waiting elements it's greater than. The stack stays monotonically decreasing.

---

## 15. Prefix Sum

### 🧠 Intuition

Precompute cumulative sums so that any **range sum** can be answered in O(1). `sum(i..j) = prefix[j+1] - prefix[i]`.

### 🔑 When to Use
- Range sum queries
- Subarray sum equals K
- Contiguous array problems
- Keywords: "subarray sum", "range query", "cumulative"

### ☕ Java Solution — Subarray Sum Equals K (LeetCode #560)

```java
import java.util.*;

public class PrefixSum {

    /**
     * Counts number of contiguous subarrays that sum to k.
     *
     * @param nums Array of integers (can be negative)
     * @param k    Target sum
     * @return     Count of subarrays with sum == k
     */
    public static int subarraySum(int[] nums, int k) {
        // Map: prefix_sum → count of times this prefix sum has occurred
        Map<Integer, Integer> prefixMap = new HashMap<>();
        prefixMap.put(0, 1);            // Base case: empty prefix has sum 0

        int currentSum = 0;             // Running prefix sum
        int count = 0;                  // Result counter

        for (int num : nums) {
            currentSum += num;          // Update running sum

            // If (currentSum - k) exists in map, those are valid start points
            if (prefixMap.containsKey(currentSum - k)) {
                count += prefixMap.get(currentSum - k);  // Add number of ways
            }

            // Update map with current prefix sum
            prefixMap.put(currentSum, prefixMap.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: nums = [1, 1, 1], k = 2

prefixMap = {0: 1}  (base case)

i=0, num=1:
  currentSum = 1
  Check: 1 - 2 = -1 → NOT in map
  Map: {0:1, 1:1}
  count = 0

i=1, num=1:
  currentSum = 2
  Check: 2 - 2 = 0 → IN map! count += 1
  Map: {0:1, 1:1, 2:1}
  count = 1                ← subarray [1,1] (index 0-1)

i=2, num=1:
  currentSum = 3
  Check: 3 - 2 = 1 → IN map! count += 1
  Map: {0:1, 1:1, 2:1, 3:1}
  count = 2                ← subarray [1,1] (index 1-2)

Visualization:
  Index:     0    1    2
  Value:   [ 1,   1,   1 ]
  Prefix:    1    2    3

  Subarrays summing to 2:
  [1, 1]  (idx 0-1) → prefix[2] - prefix[0] = 2 - 0 = 2 ✓
  [1, 1]  (idx 1-2) → prefix[3] - prefix[1] = 3 - 1 = 2 ✓

Answer: 2
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — single pass through array |
| **Space Complexity** | O(n) — HashMap stores up to n prefix sums |

### 🧩 How to Remember for Interview

> **"What do I need to subtract?"** — If my current prefix sum is `S`, and I want 
> a subarray summing to `k`, then I need a previous prefix sum of `S - k`. The HashMap counts how many such starting points exist.

---

## 16. Backtracking

### 🧠 Intuition

Explore all possibilities by building solutions **incrementally**. If a partial solution can't lead to a valid answer, **backtrack** (undo the last choice) and try the next option. Like navigating a decision tree.

### 🔑 When to Use
- Generate permutations/combinations/subsets
- Sudoku solver, N-Queens
- Word search in grid
- Keywords: "all combinations", "generate all", "permutations", "subsets", "valid arrangements"

### ☕ Java Solution — Subsets (LeetCode #78)

```java
import java.util.*;

public class Backtracking {

    /**
     * Generates all possible subsets (power set) of the input array.
     *
     * @param nums Array of distinct integers
     * @return     List of all subsets
     */
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();  // All subsets
        backtrack(nums, 0, new ArrayList<>(), result);   // Start backtracking
        return result;
    }

    private static void backtrack(int[] nums, int start,
                                   List<Integer> current,
                                   List<List<Integer>> result) {
        result.add(new ArrayList<>(current));  // Add current subset (copy!)

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);             // CHOOSE: include nums[i]
            backtrack(nums, i + 1, current, result); // EXPLORE: recurse
            current.remove(current.size() - 1); // UN-CHOOSE: backtrack
        }
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: nums = [1, 2, 3]

Decision Tree:
                         []
                /         |         \
             [1]         [2]        [3]
            /   \         |
         [1,2]  [1,3]   [2,3]
          |
       [1,2,3]

Backtracking trace:
  start=0, current=[]           → add []
  ├─ i=0: add 1 → [1]          → add [1]
  │  ├─ i=1: add 2 → [1,2]     → add [1,2]
  │  │  └─ i=2: add 3 → [1,2,3] → add [1,2,3]
  │  │     remove 3 → [1,2]     (backtrack)
  │  │  remove 2 → [1]          (backtrack)
  │  └─ i=2: add 3 → [1,3]     → add [1,3]
  │     remove 3 → [1]          (backtrack)
  │  remove 1 → []              (backtrack)
  ├─ i=1: add 2 → [2]          → add [2]
  │  └─ i=2: add 3 → [2,3]     → add [2,3]
  │     remove 3 → [2]          (backtrack)
  │  remove 2 → []              (backtrack)
  └─ i=2: add 3 → [3]          → add [3]
     remove 3 → []              (backtrack)

Answer: [[], [1], [1,2], [1,2,3], [1,3], [2], [2,3], [3]]
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n × 2ⁿ) — 2ⁿ subsets, each takes O(n) to copy |
| **Space Complexity** | O(n) — recursion depth (not counting output) |

### 🧩 How to Remember for Interview

> **"Choose → Explore → Un-choose"** — The three sacred steps of backtracking.
> Make a choice, dive deeper, then undo your choice to try the next option. Like trying keys on a lock — insert, test, remove, try next.

---

## 17. Dynamic Programming (Overview)

### 🧠 Intuition

Break problems into **overlapping subproblems** and store results to avoid redundant computation. Two approaches: top-down (memoization) or bottom-up (tabulation).

### 🔑 Sub-patterns
- **DP on Grids**: Unique paths, minimum path sum
- **DP on Strings**: Longest common subsequence, edit distance
- **DP on Stocks**: Buy/sell stock problems
- **Partition DP (MCM)**: Matrix chain multiplication, palindrome partitioning
- **Knapsack variants**: 0/1 knapsack, unbounded, subset sum

### ☕ Java Solution — Climbing Stairs (Classic DP)

```java
public class DynamicProgramming {

    /**
     * Number of distinct ways to climb n stairs (1 or 2 steps at a time).
     * This is essentially the Fibonacci sequence!
     *
     * @param n Number of stairs
     * @return  Number of distinct ways
     */
    public static int climbStairs(int n) {
        if (n <= 2) return n;            // Base: 1 stair→1 way, 2 stairs→2 ways

        int prev2 = 1;                   // dp[i-2]: ways to reach 2 steps back
        int prev1 = 2;                   // dp[i-1]: ways to reach 1 step back
        int current = 0;                 // dp[i]: ways to reach current step

        for (int i = 3; i <= n; i++) {
            current = prev1 + prev2;     // Can arrive from 1 step back OR 2 steps back
            prev2 = prev1;               // Shift window forward
            prev1 = current;             // Shift window forward
        }

        return current;                  // Ways to reach step n
    }
}
```

### 🎨 Dry Run — ASCII Art

```
Input: n = 5

Building up from base cases:

Step:     1    2    3    4    5
Ways:     1    2    3    5    8
          ↑    ↑    ↑    ↑    ↑
         base base  1+2  2+3  3+5

Visualization of choices at each step:
                                    ┌──── Step 5 (8 ways) ────┐
                              ┌── Step 4 (5)──┐         ┌── Step 3 (3)──┐
                        ┌─Step 3(3)─┐    ┌─Step 2(2)  Step 2(2)    Step 1(1)
                     Step 2(2)  Step 1(1)

Optimized space — only track two previous values:

  i=3: current = 2 + 1 = 3    prev2=1→2, prev1=2→3
  i=4: current = 3 + 2 = 5    prev2=2→3, prev1=3→5
  i=5: current = 5 + 3 = 8    prev2=3→5, prev1=5→8

Answer: 8
```

### ⏱️ Complexity

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(n) — single pass from 3 to n |
| **Space Complexity** | O(1) — only two variables (optimized from O(n) array) |

### 🧩 How to Remember for Interview

> **"Current = sum of previous choices"** — At any step, you could have come from 
> 1 step back OR 2 steps back. So ways[i] = ways[i-1] + ways[i-2]. This is the Fibonacci pattern hiding in disguise!

---

## 📊 Master Cheat Sheet — Pattern Recognition

| Pattern | Key Signal | Data Structure | Time |
|---------|-----------|----------------|------|
| **Sliding Window** | Contiguous subarray/substring | Array/String | O(n) |
| **Two Pointers** | Sorted array, pair/triplet | Sorted Array | O(n) |
| **Fast & Slow** | Cycle detection, middle | Linked List | O(n) |
| **Merge Intervals** | Overlapping ranges | Sorted intervals | O(n log n) |
| **Cyclic Sort** | Numbers in range [1,n] | Array in-place | O(n) |
| **Reverse Linked List** | Reverse in-place | Linked List | O(n) |
| **Modified Binary Search** | Sorted/rotated search | Sorted Array | O(log n) |
| **BFS** | Level-by-level, shortest path | Queue + Graph/Tree | O(V+E) |
| **DFS** | All paths, depth-first | Stack/Recursion | O(V+E) |
| **Two Heaps** | Median, balance halves | Max-Heap + Min-Heap | O(log n) |
| **Top K** | Kth largest/frequent | Min-Heap of size K | O(n log k) |
| **K-way Merge** | K sorted inputs | Min-Heap | O(N log K) |
| **Topological Sort** | Dependencies/ordering | Queue + In-degree | O(V+E) |
| **Monotonic Stack** | Next greater/smaller | Stack | O(n) |
| **Prefix Sum** | Range sums, subarray sum=k | HashMap | O(n) |
| **Backtracking** | All combinations/permutations | Recursion | O(2ⁿ) or O(n!) |
| **Dynamic Programming** | Optimal substructure + overlap | Array/Table | Varies |

---

## 🎯 Interview Quick-Fire Memory Mnemonics

```
┌──────────────────────────────────────────────────────────────────────┐
│                    PATTERN MEMORY PALACE                              │
├──────────────────────────────────────────────────────────────────────┤
│                                                                      │
│  🪟  Sliding Window    → Train window: add right, remove left       │
│  👉👈 Two Pointers     → Squeeze from both ends                     │
│  🐢🐇 Fast & Slow     → Tortoise & Hare on circular track          │
│  📐  Merge Intervals  → Sort, then stitch overlapping patches       │
│  🪑  Cyclic Sort      → Everyone to their numbered seat             │
│  🔄  Reverse LL       → Save, Flip, Move (3-step dance)            │
│  🔍  Binary Search    → Find sorted half, decide which side         │
│  🌊  BFS              → Ripples in a pond (level by level)          │
│  🕳️  DFS              → Maze exploration (go deep, backtrack)       │
│  ⚖️  Two Heaps        → Split stream in half at the median          │
│  🏆  Top K            → Small heap, big answers (survivors win)     │
│  🔀  K-way Merge      → K lanes merging, pick smallest              │
│  📋  Topological Sort → Prerequisites first! (no in-degree = go)    │
│  📚  Monotonic Stack  → Unresolved questions waiting for answer      │
│  ➕  Prefix Sum       → "What do I need to subtract?" (HashMap)     │
│  ↩️  Backtracking     → Choose → Explore → Un-choose                │
│  🧮  DP               → Don't recompute — remember & reuse!         │
│                                                                      │
└──────────────────────────────────────────────────────────────────────┘
```

---

## 📝 How to Use This Guide

1. **Identify the pattern** — Read the problem, match keywords to the cheat sheet
2. **Write the template** — Use the Java code above as your starting skeleton
3. **Dry run on paper** — Draw the ASCII art trace for the given example
4. **State complexity** — Always mention TC and SC to the interviewer
5. **Explain trade-offs** — Why this pattern over brute force?

---

## 🏁 Final Tips for Interviews

1. **Always clarify** — Ask about edge cases, constraints, and expected output format
2. **Think out loud** — Walk through your thought process as you identify the pattern
3. **Start brute force** — Mention the naive approach, then optimize to the pattern
4. **Test your code** — Walk through one example manually after writing code
5. **Know the WHY** — Understand why each pattern works, not just how to code it

---
