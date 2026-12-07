# Blind 75 – LeetCode Practice Questions

Each question title links to its official LeetCode problem. Problems are grouped by topic, with descriptions and sample test cases.

## 1. Array

### 1. <a href="https://leetcode.com/problems/two-sum/" target="_blank" rel="noopener noreferrer">Two Sum</a>

Given an integer array `nums` and an integer `target`, return the indices of the two numbers whose sum equals `target`.

You may assume exactly one solution exists, and you cannot use the same element twice.

**Example 1:**

**Input:** `nums = [2,7,11,15], target = 9`

**Output:** `[0,1]`

**Explanation:** `nums[0] + nums[1] = 2 + 7 = 9`.

### 2. <a href="https://leetcode.com/problems/best-time-to-buy-and-sell-stock/" target="_blank" rel="noopener noreferrer">Best Time to Buy and Sell Stock</a>

You are given an array `prices` where `prices[i]` represents the price of a stock on day `i`.

Choose one day to buy and a later day to sell. Return the maximum profit you can achieve. If no profit is possible, return `0`.

**Example 1:**

**Input:** `prices = [7,1,5,3,6,4]`

**Output:** `5`

**Explanation:** Buy at price `1` and sell at price `6`. Profit = `6 - 1 = 5`.

### 3. <a href="https://leetcode.com/problems/contains-duplicate/" target="_blank" rel="noopener noreferrer">Contains Duplicate</a>

Given an integer array `nums`, return `true` if any value appears at least twice. Return `false` if every element is distinct.

**Example 1:**

**Input:** `nums = [1,2,3,1]`

**Output:** `true`

**Explanation:** The number `1` appears twice.

### 4. <a href="https://leetcode.com/problems/product-of-array-except-self/" target="_blank" rel="noopener noreferrer">Product of Array Except Self</a>

Given an integer array `nums`, return an array `answer` where `answer[i]` is the product of all elements in `nums` except `nums[i]`.

You must solve it without using division and in O(n) time.

**Example 1:**

**Input:** `nums = [1,2,3,4]`

**Output:** `[24,12,8,6]`

**Explanation:**
- Index 0: `2 × 3 × 4 = 24`
- Index 1: `1 × 3 × 4 = 12`
- Index 2: `1 × 2 × 4 = 8`
- Index 3: `1 × 2 × 3 = 6`

### 5. <a href="https://leetcode.com/problems/maximum-subarray/" target="_blank" rel="noopener noreferrer">Maximum Subarray</a>

Given an integer array `nums`, find the subarray with the largest sum, and return its sum.

**Example 1:**

**Input:** `nums = [-2,1,-3,4,-1,2,1,-5,4]`

**Output:** `6`

**Explanation:** The subarray `[4,-1,2,1]` has the largest sum, `6`.

**Example 2:**

**Input:** `nums = [1]`

**Output:** `1`

**Example 3:**

**Input:** `nums = [5,4,-1,7,8]`

**Output:** `23`

**Explanation:** The entire array has the largest sum, `23`.

### 6. <a href="https://leetcode.com/problems/maximum-product-subarray/" target="_blank" rel="noopener noreferrer">Maximum Product Subarray</a>

Given an integer array `nums`, find a contiguous subarray that has the largest product, and return that product.

**Example 1:**

**Input:** `nums = [2,3,-2,4]`

**Output:** `6`

**Explanation:** The subarray `[2,3]` has the maximum product, `6`.

**Example 2:**

**Input:** `nums = [-2,0,-1]`

**Output:** `0`

### 7. <a href="https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/" target="_blank" rel="noopener noreferrer">Find Minimum in Rotated Sorted Array</a>

Suppose an array sorted in ascending order is rotated between 1 and `n` times.

Given the rotated array `nums` containing unique elements, return the minimum element.

Your solution must run in O(log n) time.

**Example 1:**

**Input:** `nums = [3,4,5,1,2]`

**Output:** `1`

**Example 2:**

**Input:** `nums = [4,5,6,7,0,1,2]`

**Output:** `0`

### 8. <a href="https://leetcode.com/problems/search-in-rotated-sorted-array/" target="_blank" rel="noopener noreferrer">Search in Rotated Sorted Array</a>

Given a sorted array of distinct integers that has been rotated at an unknown pivot, and a target value, return the index of the target.

If the target does not exist, return `-1`.

Your solution must run in O(log n) time.

**Example 1:**

**Input:** `nums = [4,5,6,7,0,1,2], target = 0`

**Output:** `4`

**Example 2:**

**Input:** `nums = [4,5,6,7,0,1,2], target = 3`

**Output:** `-1`

### 9. <a href="https://leetcode.com/problems/3sum/" target="_blank" rel="noopener noreferrer">3Sum</a>

Given an integer array `nums`, return all unique triplets `[nums[i], nums[j], nums[k]]` such that:

`i != j`, `i != k`, `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.

The solution must not contain duplicate triplets.

**Example 1:**

**Input:** `nums = [-1,0,1,2,-1,-4]`

**Output:** `[[-1,-1,2],[-1,0,1]]`

**Explanation:** Both triplets have a sum of zero.

### 10. <a href="https://leetcode.com/problems/container-with-most-water/" target="_blank" rel="noopener noreferrer">Container With Most Water</a>

You are given an integer array `height` representing vertical lines.

Choose two lines that, together with the x-axis, form a container. Return the maximum amount of water the container can store.

**Example 1:**

**Input:** `height = [1,8,6,2,5,4,8,3,7]`

**Output:** `49`

**Explanation:** The lines at indices `1` and `8` form a container with area `7 × 7 = 49`.

---

## 2. Binary

### 11. <a href="https://leetcode.com/problems/sum-of-two-integers/" target="_blank" rel="noopener noreferrer">Sum of Two Integers</a>

Given two integers `a` and `b`, return their sum without using the `+` and `-` operators.

**Example 1:**

**Input:** `a = 1, b = 2`

**Output:** `3`

**Example 2:**

**Input:** `a = 2, b = 3`

**Output:** `5`

### 12. <a href="https://leetcode.com/problems/number-of-1-bits/" target="_blank" rel="noopener noreferrer">Number of 1 Bits</a>

Given a positive integer `n`, return the number of set bits (bits with value `1`) in its binary representation.

**Example 1:**

**Input:** `n = 11`

**Output:** `3`

**Explanation:** The binary representation of `11` is `1011`, which contains three set bits.

**Example 2:**

**Input:** `n = 128`

**Output:** `1`

### 13. <a href="https://leetcode.com/problems/counting-bits/" target="_blank" rel="noopener noreferrer">Counting Bits</a>

Given an integer `n`, return an array `ans` of length `n + 1`, where `ans[i]` is the number of set bits in the binary representation of `i`.

**Example 1:**

**Input:** `n = 2`

**Output:** `[0,1,1]`

**Example 2:**

**Input:** `n = 5`

**Output:** `[0,1,1,2,1,2]`

### 14. <a href="https://leetcode.com/problems/missing-number/" target="_blank" rel="noopener noreferrer">Missing Number</a>

Given an array `nums` containing `n` distinct numbers in the range `[0,n]`, return the only number in the range that is missing from the array.

**Example 1:**

**Input:** `nums = [3,0,1]`

**Output:** `2`

**Example 2:**

**Input:** `nums = [0,1]`

**Output:** `2`

### 15. <a href="https://leetcode.com/problems/reverse-bits/" target="_blank" rel="noopener noreferrer">Reverse Bits</a>

Reverse the bits of a given 32-bit unsigned integer and return the resulting integer.

**Example 1:**

**Input:** `n = 00000010100101000001111010011100`

**Output:** `964176192`

**Explanation:** The reversed binary representation is `00111001011110000010100101000000`.

---

## 3. Dynamic Programming

### 16. <a href="https://leetcode.com/problems/climbing-stairs/" target="_blank" rel="noopener noreferrer">Climbing Stairs</a>

You are climbing a staircase with `n` steps.

Each time you can climb either one step or two steps. Return the number of distinct ways to reach the top.

**Example 1:**

**Input:** `n = 2`

**Output:** `2`

**Explanation:** There are two ways: `1 + 1` or `2`.

**Example 2:**

**Input:** `n = 3`

**Output:** `3`

**Explanation:** There are three ways: `1 + 1 + 1`, `1 + 2`, and `2 + 1`.

### 17. <a href="https://leetcode.com/problems/coin-change/" target="_blank" rel="noopener noreferrer">Coin Change</a>

You are given an integer array `coins` representing different coin denominations and an integer `amount` representing the total amount of money.

Return the fewest number of coins needed to make up that amount.

If the amount cannot be made up by any combination of coins, return `-1`.

**Example 1:**

**Input:** `coins = [1,2,5], amount = 11`

**Output:** `3`

**Explanation:** `11 = 5 + 5 + 1`.

**Example 2:**

**Input:** `coins = [2], amount = 3`

**Output:** `-1`

### 18. <a href="https://leetcode.com/problems/longest-increasing-subsequence/" target="_blank" rel="noopener noreferrer">Longest Increasing Subsequence</a>

Given an integer array `nums`, return the length of the longest strictly increasing subsequence.

A subsequence does not need to be contiguous.

**Example 1:**

**Input:** `nums = [10,9,2,5,3,7,101,18]`

**Output:** `4`

**Explanation:** One longest increasing subsequence is `[2,3,7,101]`.

**Example 2:**

**Input:** `nums = [0,1,0,3,2,3]`

**Output:** `4`

### 19. <a href="https://leetcode.com/problems/longest-common-subsequence/" target="_blank" rel="noopener noreferrer">Longest Common Subsequence</a>

Given two strings `text1` and `text2`, return the length of their longest common subsequence.

A subsequence is formed by deleting zero or more characters without changing the relative order of the remaining characters.

**Example 1:**

**Input:** `text1 = "abcde", text2 = "ace"`

**Output:** `3`

**Explanation:** The longest common subsequence is `"ace"`.

**Example 2:**

**Input:** `text1 = "abc", text2 = "def"`

**Output:** `0`

### 20. <a href="https://leetcode.com/problems/word-break/" target="_blank" rel="noopener noreferrer">Word Break</a>

Given a string `s` and a dictionary of strings `wordDict`, determine whether `s` can be segmented into a sequence of one or more dictionary words.

A dictionary word may be reused multiple times.

**Example 1:**

**Input:** `s = "leetcode", wordDict = ["leet","code"]`

**Output:** `true`

**Explanation:** The string can be segmented as `"leet code"`.

**Example 2:**

**Input:** `s = "applepenapple", wordDict = ["apple","pen"]`

**Output:** `true`

### 21. <a href="https://leetcode.com/problems/combination-sum-iv/" target="_blank" rel="noopener noreferrer">Combination Sum IV</a>

Given an array of distinct positive integers `nums` and a target integer `target`, return the number of possible combinations that add up to the target.

Different orders of the same numbers count as different combinations.

**Example 1:**

**Input:** `nums = [1,2,3], target = 4`

**Output:** `7`

**Explanation:** The combinations are:

- `1 + 1 + 1 + 1`
- `1 + 1 + 2`
- `1 + 2 + 1`
- `2 + 1 + 1`
- `2 + 2`
- `1 + 3`
- `3 + 1`

### 22. <a href="https://leetcode.com/problems/house-robber/" target="_blank" rel="noopener noreferrer">House Robber</a>

You are a professional robber planning to rob houses along a street.

Each house contains some money. You cannot rob two adjacent houses because the security system will alert the police.

Given an integer array `nums`, return the maximum amount of money you can rob.

**Example 1:**

**Input:** `nums = [1,2,3,1]`

**Output:** `4`

**Explanation:** Rob the first and third houses: `1 + 3 = 4`.

**Example 2:**

**Input:** `nums = [2,7,9,3,1]`

**Output:** `12`

### 23. <a href="https://leetcode.com/problems/house-robber-ii/" target="_blank" rel="noopener noreferrer">House Robber II</a>

All houses are arranged in a circle. The first and last houses are adjacent.

You cannot rob two adjacent houses. Return the maximum amount of money you can rob.

**Example 1:**

**Input:** `nums = [2,3,2]`

**Output:** `3`

**Explanation:** You cannot rob both the first and last houses. Rob the middle house.

**Example 2:**

**Input:** `nums = [1,2,3,1]`

**Output:** `4`

### 24. <a href="https://leetcode.com/problems/decode-ways/" target="_blank" rel="noopener noreferrer">Decode Ways</a>

A message containing letters from `A` to `Z` can be encoded using numbers:

- `A = 1`
- `B = 2`
- ...
- `Z = 26`

Given a string `s` containing digits, return the number of ways to decode it.

A leading or standalone zero cannot be decoded.

**Example 1:**

**Input:** `s = "12"`

**Output:** `2`

**Explanation:** It can be decoded as `"AB"` or `"L"`.

**Example 2:**

**Input:** `s = "226"`

**Output:** `3`

**Explanation:** It can be decoded as `"BZ"`, `"VF"`, or `"BBF"`.

### 25. <a href="https://leetcode.com/problems/unique-paths/" target="_blank" rel="noopener noreferrer">Unique Paths</a>

There is an `m x n` grid. A robot starts at the top-left corner and wants to reach the bottom-right corner.

The robot can only move right or down.

Return the number of possible unique paths.

**Example 1:**

**Input:** `m = 3, n = 7`

**Output:** `28`

**Example 2:**

**Input:** `m = 3, n = 2`

**Output:** `3`

**Explanation:** The robot can move `Right → Down → Down`, `Down → Right → Down`, or `Down → Down → Right`.

### 26. <a href="https://leetcode.com/problems/jump-game/" target="_blank" rel="noopener noreferrer">Jump Game</a>

You are given an integer array `nums`. Each element represents the maximum jump length from that position.

Initially, you are at the first index. Return `true` if you can reach the last index; otherwise return `false`.

**Example 1:**

**Input:** `nums = [2,3,1,1,4]`

**Output:** `true`

**Explanation:** Jump from index `0` to index `1`, then jump to the last index.

**Example 2:**

**Input:** `nums = [3,2,1,0,4]`

**Output:** `false`

**Explanation:** You will get stuck at index `3`.

---

## 4. Graph

### 27. <a href="https://leetcode.com/problems/clone-graph/" target="_blank" rel="noopener noreferrer">Clone Graph</a>

Given a reference to a node in a connected undirected graph, return a deep copy of the graph.

Each node contains a value and a list of its neighbors.

**Example 1:**

**Input:** `adjList = [[2,4],[1,3],[2,4],[1,3]]`

**Output:** `[[2,4],[1,3],[2,4],[1,3]]`

**Explanation:** Return a new graph with the same structure and values, without reusing the original nodes.

### 28. <a href="https://leetcode.com/problems/course-schedule/" target="_blank" rel="noopener noreferrer">Course Schedule</a>

There are `numCourses` courses labeled from `0` to `numCourses - 1`.

You are given an array `prerequisites` where `prerequisites[i] = [a,b]` means you must complete course `b` before taking course `a`.

Return `true` if you can finish all courses; otherwise return `false`.

**Example 1:**

**Input:** `numCourses = 2, prerequisites = [[1,0]]`

**Output:** `true`

**Explanation:** Complete course `0` before course `1`.

**Example 2:**

**Input:** `numCourses = 2, prerequisites = [[1,0],[0,1]]`

**Output:** `false`

**Explanation:** The prerequisites form a cycle.

### 29. <a href="https://leetcode.com/problems/pacific-atlantic-water-flow/" target="_blank" rel="noopener noreferrer">Pacific Atlantic Water Flow</a>

You are given an `m x n` matrix of non-negative integers representing the height of each cell.

The Pacific Ocean touches the top and left edges. The Atlantic Ocean touches the bottom and right edges.

Water can flow from a cell to another neighboring cell if the neighboring cell's height is less than or equal to the current cell's height.

Return all coordinates where water can flow to both oceans.

**Example 1:**

**Input:**

`heights = [[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]`

**Output:**

`[[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]`

### 30. <a href="https://leetcode.com/problems/number-of-islands/" target="_blank" rel="noopener noreferrer">Number of Islands</a>

Given an `m x n` grid consisting of `'1'` (land) and `'0'` (water), return the number of islands.

An island is formed by connecting adjacent land cells horizontally or vertically.

**Example 1:**

**Input:**

`grid = [["1","1","0","0"],["1","0","0","1"],["0","0","1","1"]]`

**Output:** `2`

**Explanation:** There are two connected groups of land cells.

### 31. <a href="https://leetcode.com/problems/longest-consecutive-sequence/" target="_blank" rel="noopener noreferrer">Longest Consecutive Sequence</a>

Given an unsorted integer array `nums`, return the length of the longest consecutive elements sequence.

Your solution must run in O(n) time.

**Example 1:**

**Input:** `nums = [100,4,200,1,3,2]`

**Output:** `4`

**Explanation:** The longest consecutive sequence is `[1,2,3,4]`.

### 32. <a href="https://leetcode.com/problems/alien-dictionary/" target="_blank" rel="noopener noreferrer">Alien Dictionary</a>

Given a sorted list of words from an alien language, determine the order of characters in that language.

The words are sorted according to an unknown alphabetical order.

Return a valid character order. If the ordering is invalid or impossible, return an empty string.

**Example 1:**

**Input:** `words = ["wrt","wrf","er","ett","rftt"]`

**Output:** `"wertf"`

**Explanation:** One valid character order is `w → e → r → t → f`.

### 33. <a href="https://leetcode.com/problems/graph-valid-tree/" target="_blank" rel="noopener noreferrer">Graph Valid Tree</a>

You are given `n` nodes labeled from `0` to `n - 1` and an array of undirected edges.

Determine whether the graph forms a valid tree.

A valid tree must be connected and contain no cycles.

**Example 1:**

**Input:** `n = 5, edges = [[0,1],[0,2],[0,3],[1,4]]`

**Output:** `true`

**Example 2:**

**Input:** `n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]`

**Output:** `false`

**Explanation:** The graph contains a cycle.

### 34. <a href="https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/" target="_blank" rel="noopener noreferrer">Number of Connected Components in an Undirected Graph</a>

You are given `n` nodes and an array of undirected edges.

Return the number of connected components in the graph.

**Example 1:**

**Input:** `n = 5, edges = [[0,1],[1,2],[3,4]]`

**Output:** `2`

**Explanation:** The graph contains two connected components: `{0,1,2}` and `{3,4}`.

---

## 5. Interval

### 35. <a href="https://leetcode.com/problems/insert-interval/" target="_blank" rel="noopener noreferrer">Insert Interval</a>

You are given a list of non-overlapping intervals sorted by their start times and a new interval.

Insert the new interval into the list and merge any overlapping intervals.

Return the updated list of intervals.

**Example 1:**

**Input:** `intervals = [[1,3],[6,9]], newInterval = [2,5]`

**Output:** `[[1,5],[6,9]]`

**Explanation:** The new interval `[2,5]` overlaps with `[1,3]`, so they are merged.

### 36. <a href="https://leetcode.com/problems/merge-intervals/" target="_blank" rel="noopener noreferrer">Merge Intervals</a>

Given an array of intervals, merge all overlapping intervals and return an array of non-overlapping intervals.

**Example 1:**

**Input:** `intervals = [[1,3],[2,6],[8,10],[15,18]]`

**Output:** `[[1,6],[8,10],[15,18]]`

**Explanation:** `[1,3]` and `[2,6]` overlap and are merged into `[1,6]`.

### 37. <a href="https://leetcode.com/problems/non-overlapping-intervals/" target="_blank" rel="noopener noreferrer">Non-overlapping Intervals</a>

Given an array of intervals, return the minimum number of intervals you need to remove to make the remaining intervals non-overlapping.

**Example 1:**

**Input:** `intervals = [[1,2],[2,3],[3,4],[1,3]]`

**Output:** `1`

**Explanation:** Remove `[1,3]` to make the remaining intervals non-overlapping.

### 38. <a href="https://leetcode.com/problems/meeting-rooms/" target="_blank" rel="noopener noreferrer">Meeting Rooms</a>

Given an array of meeting time intervals, determine if a person can attend all meetings without any overlap.

Each interval contains a start time and an end time.

**Example 1:**

**Input:** `intervals = [[0,30],[5,10],[15,20]]`

**Output:** `false`

**Explanation:** The meeting `[0,30]` overlaps with the other meetings.

**Example 2:**

**Input:** `intervals = [[7,10],[2,4]]`

**Output:** `true`

### 39. <a href="https://leetcode.com/problems/meeting-rooms-ii/" target="_blank" rel="noopener noreferrer">Meeting Rooms II</a>

Given an array of meeting time intervals, return the minimum number of conference rooms required to hold all meetings.

**Example 1:**

**Input:** `intervals = [[0,30],[5,10],[15,20]]`

**Output:** `2`

**Explanation:** Two meetings overlap at a time, so two rooms are required.

**Example 2:**

**Input:** `intervals = [[7,10],[2,4]]`

**Output:** `1`

---

## 6. Linked List

### 40. <a href="https://leetcode.com/problems/reverse-linked-list/" target="_blank" rel="noopener noreferrer">Reverse Linked List</a>

Given the head of a singly linked list, reverse the list and return the new head.

**Example 1:**

**Input:** `head = [1,2,3,4,5]`

**Output:** `[5,4,3,2,1]`

**Example 2:**

**Input:** `head = [1,2]`

**Output:** `[2,1]`

### 41. <a href="https://leetcode.com/problems/linked-list-cycle/" target="_blank" rel="noopener noreferrer">Linked List Cycle</a>

Given the head of a linked list, determine whether the linked list contains a cycle.

A cycle exists if some node can be reached again by continuously following the `next` pointer.

**Example 1:**

**Input:** `head = [3,2,0,-4], pos = 1`

**Output:** `true`

**Explanation:** The tail connects to the node at index `1`, forming a cycle.

**Example 2:**

**Input:** `head = [1,2], pos = -1`

**Output:** `false`

**Explanation:** There is no cycle.

### 42. <a href="https://leetcode.com/problems/merge-two-sorted-lists/" target="_blank" rel="noopener noreferrer">Merge Two Sorted Lists</a>

You are given the heads of two sorted linked lists, `list1` and `list2`.

Merge the two lists into one sorted linked list and return its head.

**Example 1:**

**Input:** `list1 = [1,2,4], list2 = [1,3,4]`

**Output:** `[1,1,2,3,4,4]`

### 43. <a href="https://leetcode.com/problems/merge-k-sorted-lists/" target="_blank" rel="noopener noreferrer">Merge K Sorted Lists</a>

You are given an array of `k` linked lists, where each linked list is sorted in ascending order.

Merge all the linked lists into one sorted linked list and return its head.

**Example 1:**

**Input:** `lists = [[1,4,5],[1,3,4],[2,6]]`

**Output:** `[1,1,2,3,4,4,5,6]`

**Explanation:** All three sorted linked lists are merged into one sorted list.

### 44. <a href="https://leetcode.com/problems/remove-nth-node-from-end-of-list/" target="_blank" rel="noopener noreferrer">Remove Nth Node From End of List</a>

Given the head of a linked list, remove the `nth` node from the end of the list and return its head.

**Example 1:**

**Input:** `head = [1,2,3,4,5], n = 2`

**Output:** `[1,2,3,5]`

**Explanation:** The second node from the end is `4`, so it is removed.

### 45. <a href="https://leetcode.com/problems/reorder-list/" target="_blank" rel="noopener noreferrer">Reorder List</a>

You are given the head of a singly linked list.

Reorder the list in the following pattern:

`L0 → L1 → ... → Ln-1 → Ln`

becomes:

`L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → ...`

You must reorder the list in place without changing the values inside the nodes.

**Example 1:**

**Input:** `head = [1,2,3,4]`

**Output:** `[1,4,2,3]`

**Example 2:**

**Input:** `head = [1,2,3,4,5]`

**Output:** `[1,5,2,4,3]`

---

## 7. Matrix

### 46. <a href="https://leetcode.com/problems/set-matrix-zeroes/" target="_blank" rel="noopener noreferrer">Set Matrix Zeroes</a>

Given an `m x n` integer matrix, if an element is `0`, set its entire row and column to `0`.

You must perform the operation in place.

**Example 1:**

**Input:** `matrix = [[1,1,1],[1,0,1],[1,1,1]]`

**Output:** `[[1,0,1],[0,0,0],[1,0,1]]`

**Example 2:**

**Input:** `matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]`

**Output:** `[[0,0,0,0],[0,4,5,0],[0,3,1,0]]`

### 47. <a href="https://leetcode.com/problems/spiral-matrix/" target="_blank" rel="noopener noreferrer">Spiral Matrix</a>

Given an `m x n` matrix, return all elements of the matrix in spiral order.

Start from the top-left corner and move clockwise.

**Example 1:**

**Input:** `matrix = [[1,2,3],[4,5,6],[7,8,9]]`

**Output:** `[1,2,3,6,9,8,7,4,5]`

**Example 2:**

**Input:** `matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]`

**Output:** `[1,2,3,4,8,12,11,10,9,5,6,7]`

### 48. <a href="https://leetcode.com/problems/rotate-image/" target="_blank" rel="noopener noreferrer">Rotate Image</a>

You are given an `n x n` 2D matrix representing an image.

Rotate the image by 90 degrees clockwise.

You must rotate the image in place without creating another matrix.

**Example 1:**

**Input:** `matrix = [[1,2,3],[4,5,6],[7,8,9]]`

**Output:** `[[7,4,1],[8,5,2],[9,6,3]]`

**Example 2:**

**Input:** `matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]`

**Output:** `[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]`

### 49. <a href="https://leetcode.com/problems/word-search/" target="_blank" rel="noopener noreferrer">Word Search</a>

Given an `m x n` grid of characters and a string `word`, return `true` if the word exists in the grid.

The word must be constructed from letters of sequentially adjacent cells. Adjacent cells are horizontal or vertical neighbors.

The same cell cannot be used more than once in a word.

**Example 1:**

**Input:**

`board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]]`

`word = "ABCCED"`

**Output:** `true`

**Example 2:**

**Input:**

`board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]]`

`word = "ABCB"`

**Output:** `false`

---

## 8. String

### 50. <a href="https://leetcode.com/problems/longest-substring-without-repeating-characters/" target="_blank" rel="noopener noreferrer">Longest Substring Without Repeating Characters</a>

Given a string `s`, find the length of the longest substring without repeating characters.

A substring must contain consecutive characters.

**Example 1:**

**Input:** `s = "abcabcbb"`

**Output:** `3`

**Explanation:** The longest substring without repeating characters is `"abc"`.

**Example 2:**

**Input:** `s = "bbbbb"`

**Output:** `1`

### 51. <a href="https://leetcode.com/problems/longest-repeating-character-replacement/" target="_blank" rel="noopener noreferrer">Longest Repeating Character Replacement</a>

You are given a string `s` consisting of uppercase English letters and an integer `k`.

You can replace at most `k` characters in the string with any other uppercase English character.

Return the length of the longest substring containing the same letter after performing at most `k` replacements.

**Example 1:**

**Input:** `s = "ABAB", k = 2`

**Output:** `4`

**Explanation:** Replace the two `A` characters with `B`, or the two `B` characters with `A`.

**Example 2:**

**Input:** `s = "AABABBA", k = 1`

**Output:** `4`

### 52. <a href="https://leetcode.com/problems/minimum-window-substring/" target="_blank" rel="noopener noreferrer">Minimum Window Substring</a>

Given two strings `s` and `t`, return the minimum window substring of `s` such that every character in `t`, including duplicate characters, is included in the window.

If no such substring exists, return an empty string.

**Example 1:**

**Input:** `s = "ADOBECODEBANC", t = "ABC"`

**Output:** `"BANC"`

**Explanation:** `"BANC"` is the smallest substring containing all characters `A`, `B`, and `C`.

**Example 2:**

**Input:** `s = "a", t = "a"`

**Output:** `"a"`

### 53. <a href="https://leetcode.com/problems/valid-anagram/" target="_blank" rel="noopener noreferrer">Valid Anagram</a>

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

An anagram contains exactly the same characters with the same frequencies, but possibly in a different order.

**Example 1:**

**Input:** `s = "anagram", t = "nagaram"`

**Output:** `true`

**Example 2:**

**Input:** `s = "rat", t = "car"`

**Output:** `false`

### 54. <a href="https://leetcode.com/problems/group-anagrams/" target="_blank" rel="noopener noreferrer">Group Anagrams</a>

Given an array of strings `strs`, group the anagrams together.

You can return the answer in any order.

**Example 1:**

**Input:** `strs = ["eat","tea","tan","ate","nat","bat"]`

**Output:** `[["bat"],["nat","tan"],["ate","eat","tea"]]`

**Explanation:** Strings that contain the same characters with the same frequencies belong in the same group.

**Example 2:**

**Input:** `strs = [""]`

**Output:** `[[""]]`

### 55. <a href="https://leetcode.com/problems/valid-parentheses/" target="_blank" rel="noopener noreferrer">Valid Parentheses</a>

Given a string `s` containing only the characters `(`, `)`, `{`, `}`, `[` and `]`, determine whether the input string is valid.

A string is valid if:
- Every opening bracket has a matching closing bracket of the same type.
- Brackets are closed in the correct order.

**Example 1:**

**Input:** `s = "()"`

**Output:** `true`

**Example 2:**

**Input:** `s = "()[]{}"`

**Output:** `true`

**Example 3:**

**Input:** `s = "(]"`

**Output:** `false`

### 56. <a href="https://leetcode.com/problems/valid-palindrome/" target="_blank" rel="noopener noreferrer">Valid Palindrome</a>

Given a string `s`, determine whether it is a palindrome after converting uppercase letters to lowercase and removing all non-alphanumeric characters.

**Example 1:**

**Input:** `s = "A man, a plan, a canal: Panama"`

**Output:** `true`

**Explanation:** After removing spaces and punctuation and converting to lowercase, the string becomes `"amanaplanacanalpanama"`.

**Example 2:**

**Input:** `s = "race a car"`

**Output:** `false`

### 57. <a href="https://leetcode.com/problems/longest-palindromic-substring/" target="_blank" rel="noopener noreferrer">Longest Palindromic Substring</a>

Given a string `s`, return the longest palindromic substring in `s`.

A palindrome reads the same forward and backward.

**Example 1:**

**Input:** `s = "babad"`

**Output:** `"bab"`

**Explanation:** `"aba"` is also a valid answer.

**Example 2:**

**Input:** `s = "cbbd"`

**Output:** `"bb"`

### 58. <a href="https://leetcode.com/problems/palindromic-substrings/" target="_blank" rel="noopener noreferrer">Palindromic Substrings</a>

Given a string `s`, return the number of palindromic substrings in it.

A substring is a contiguous sequence of characters. Different starting positions count as different substrings, even if their contents are identical.

**Example 1:**

**Input:** `s = "abc"`

**Output:** `3`

**Explanation:** The palindromic substrings are `"a"`, `"b"`, and `"c"`.

**Example 2:**

**Input:** `s = "aaa"`

**Output:** `6`

**Explanation:** The palindromic substrings are `"a"` three times, `"aa"` two times, and `"aaa"` once.

### 59. <a href="https://leetcode.com/problems/encode-and-decode-strings/" target="_blank" rel="noopener noreferrer">Encode and Decode Strings</a>

Design an algorithm to encode a list of strings into a single string and decode that string back into the original list.

The encoding must preserve all string contents, including empty strings and strings containing special characters.

**Example 1:**

**Input:** `["hello","world"]`

**Encoded Output:** A single encoded string.

**Decoded Output:** `["hello","world"]`

**Explanation:** Decoding the encoded string must reproduce the original list exactly. The encoding format is up to your implementation.

---

## 9. Tree

### 60. <a href="https://leetcode.com/problems/maximum-depth-of-binary-tree/" target="_blank" rel="noopener noreferrer">Maximum Depth of Binary Tree</a>

Given the root of a binary tree, return its maximum depth.

The maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.

**Example 1:**

**Input:** `root = [3,9,20,null,null,15,7]`

**Output:** `3`

**Explanation:** The longest path contains three nodes: `3 → 20 → 15` or `3 → 20 → 7`.

**Example 2:**

**Input:** `root = [1,null,2]`

**Output:** `2`

### 61. <a href="https://leetcode.com/problems/same-tree/" target="_blank" rel="noopener noreferrer">Same Tree</a>

Given the roots of two binary trees `p` and `q`, determine whether they are the same.

Two binary trees are considered the same if they are structurally identical and their corresponding nodes have the same values.

**Example 1:**

**Input:** `p = [1,2,3], q = [1,2,3]`

**Output:** `true`

**Example 2:**

**Input:** `p = [1,2], q = [1,null,2]`

**Output:** `false`

### 62. <a href="https://leetcode.com/problems/invert-binary-tree/" target="_blank" rel="noopener noreferrer">Invert Binary Tree</a>

Given the root of a binary tree, invert the tree and return its root.

Inverting a tree means swapping the left and right children of every node.

**Example 1:**

**Input:** `root = [4,2,7,1,3,6,9]`

**Output:** `[4,7,2,9,6,3,1]`

**Explanation:** Every node's left and right subtrees are swapped.

### 63. <a href="https://leetcode.com/problems/binary-tree-maximum-path-sum/" target="_blank" rel="noopener noreferrer">Binary Tree Maximum Path Sum</a>

A path in a binary tree is a sequence of nodes where each pair of adjacent nodes is connected by an edge.

A path may start and end at any nodes, but it cannot visit the same node more than once.

Given the root of a binary tree, return the maximum path sum.

**Example 1:**

**Input:** `root = [1,2,3]`

**Output:** `6`

**Explanation:** The path `2 → 1 → 3` has the maximum sum: `2 + 1 + 3 = 6`.

**Example 2:**

**Input:** `root = [-10,9,20,null,null,15,7]`

**Output:** `42`

**Explanation:** The path `15 → 20 → 7` has the maximum sum.

### 64. <a href="https://leetcode.com/problems/binary-tree-level-order-traversal/" target="_blank" rel="noopener noreferrer">Binary Tree Level Order Traversal</a>

Given the root of a binary tree, return its level-order traversal.

Level-order traversal means visiting nodes level by level from left to right.

**Example 1:**

**Input:** `root = [3,9,20,null,null,15,7]`

**Output:** `[[3],[9,20],[15,7]]`

**Example 2:**

**Input:** `root = [1]`

**Output:** `[[1]]`

### 65. <a href="https://leetcode.com/problems/serialize-and-deserialize-binary-tree/" target="_blank" rel="noopener noreferrer">Serialize and Deserialize Binary Tree</a>

Design an algorithm to serialize and deserialize a binary tree.

Serialization converts a binary tree into a string.

Deserialization converts the string back into the original binary tree.

The deserialized tree must have the same structure and node values as the original tree.

**Example 1:**

**Input:** `root = [1,2,3,null,null,4,5]`

**Serialized Output:** A string representing the tree, including null child information.

**Deserialized Output:** `[1,2,3,null,null,4,5]`

**Explanation:** The tree reconstructed from the serialized string must be identical to the original tree.

### 66. <a href="https://leetcode.com/problems/subtree-of-another-tree/" target="_blank" rel="noopener noreferrer">Subtree of Another Tree</a>

Given the roots of two binary trees `root` and `subRoot`, return `true` if `subRoot` is a subtree of `root`.

A subtree must match both the structure and values of a part of the main tree.

**Example 1:**

**Input:** `root = [3,4,5,1,2], subRoot = [4,1,2]`

**Output:** `true`

**Example 2:**

**Input:** `root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]`

**Output:** `false`

### 67. <a href="https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/" target="_blank" rel="noopener noreferrer">Construct Binary Tree from Preorder and Inorder Traversal</a>

Given two integer arrays `preorder` and `inorder`, where `preorder` is the preorder traversal of a binary tree and `inorder` is the inorder traversal of the same tree, construct and return the binary tree.

Assume all values are unique.

**Example 1:**

**Input:** `preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]`

**Output:** `[3,9,20,null,null,15,7]`

**Explanation:** Reconstruct the binary tree using the given traversal arrays.

### 68. <a href="https://leetcode.com/problems/validate-binary-search-tree/" target="_blank" rel="noopener noreferrer">Validate Binary Search Tree</a>

Given the root of a binary tree, determine whether it is a valid binary search tree (BST).

A valid BST must satisfy:
- All nodes in the left subtree of a node contain smaller values.
- All nodes in the right subtree contain larger values.
- Both left and right subtrees must also be valid BSTs.

**Example 1:**

**Input:** `root = [2,1,3]`

**Output:** `true`

**Example 2:**

**Input:** `root = [5,1,4,null,null,3,6]`

**Output:** `false`

**Explanation:** Node `3` is in the right subtree of `5` but is smaller than `5`.

### 69. <a href="https://leetcode.com/problems/kth-smallest-element-in-a-bst/" target="_blank" rel="noopener noreferrer">Kth Smallest Element in a BST</a>

Given the root of a binary search tree and an integer `k`, return the `k`th smallest value among all the nodes in the tree.

**Example 1:**

**Input:** `root = [3,1,4,null,2], k = 1`

**Output:** `1`

**Example 2:**

**Input:** `root = [5,3,6,2,4,null,null,1], k = 3`

**Output:** `3`

### 70. <a href="https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/" target="_blank" rel="noopener noreferrer">Lowest Common Ancestor of a Binary Search Tree</a>

Given a binary search tree and two nodes `p` and `q`, find their lowest common ancestor (LCA).

The lowest common ancestor is the lowest node in the tree that has both `p` and `q` as descendants. A node can be a descendant of itself.

**Example 1:**

**Input:** `root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8`

**Output:** `6`

**Explanation:** Node `6` is the lowest node that has both `2` and `8` as descendants.

**Example 2:**

**Input:** `root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4`

**Output:** `2`

### 71. <a href="https://leetcode.com/problems/implement-trie-prefix-tree/" target="_blank" rel="noopener noreferrer">Implement Trie (Prefix Tree)</a>

Implement a trie (prefix tree) that supports the following operations:

- `insert(word)`: Inserts a word into the trie.
- `search(word)`: Returns `true` if the word exists in the trie.
- `startsWith(prefix)`: Returns `true` if any stored word starts with the given prefix.

**Example 1:**

**Input:**

`insert("apple")`

`search("apple")`

`search("app")`

`startsWith("app")`

`insert("app")`

`search("app")`

**Output:**

`null, true, false, true, null, true`

**Explanation:** Initially `"apple"` exists, but `"app"` is not yet a complete stored word. After inserting `"app"`, searching for it returns `true`.

### 72. <a href="https://leetcode.com/problems/design-add-and-search-words-data-structure/" target="_blank" rel="noopener noreferrer">Design Add and Search Words Data Structure</a>

Design a data structure that supports adding words and searching for words.

Implement the following operations:

- `addWord(word)`: Adds a word to the data structure.
- `search(word)`: Returns `true` if a matching word exists.

The search pattern may contain `.` characters, where each dot can represent any single letter.

**Example 1:**

**Input:**

`addWord("bad")`

`addWord("dad")`

`addWord("mad")`

`search("pad")`

`search("bad")`

`search(".ad")`

`search("b..")`

**Output:**

`null, null, null, false, true, true, true`

**Explanation:** `"."` matches any one character.

### 73. <a href="https://leetcode.com/problems/word-search-ii/" target="_blank" rel="noopener noreferrer">Word Search II</a>

Given an `m x n` board of characters and a list of strings `words`, return all words that can be found in the board.

A word can be constructed from letters of sequentially adjacent cells. Adjacent cells are horizontal or vertical neighbors.

The same cell cannot be used more than once in a word.

**Example 1:**

**Input:**

`board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]]`

`words = ["oath","pea","eat","rain"]`

**Output:** `["eat","oath"]`

**Explanation:** The words `"eat"` and `"oath"` can be formed using adjacent cells.

---

## 10. Heap

### 74. <a href="https://leetcode.com/problems/merge-k-sorted-lists/" target="_blank" rel="noopener noreferrer">Merge K Sorted Lists</a>

You are given an array of `k` linked lists, where each linked list is sorted in ascending order.

Merge all the linked lists into one sorted linked list and return its head.

**Example 1:**

**Input:** `lists = [[1,4,5],[1,3,4],[2,6]]`

**Output:** `[1,1,2,3,4,4,5,6]`

**Explanation:** All three sorted linked lists are merged into one sorted linked list.

### 75. <a href="https://leetcode.com/problems/top-k-frequent-elements/" target="_blank" rel="noopener noreferrer">Top K Frequent Elements</a>

Given an integer array `nums` and an integer `k`, return the `k` most frequent elements.

You may return the answer in any order.

Your algorithm should be better than O(n log n).

**Example 1:**

**Input:** `nums = [1,1,1,2,2,3], k = 2`

**Output:** `[1,2]`

**Explanation:** `1` appears three times and `2` appears twice.

**Example 2:**

**Input:** `nums = [1], k = 1`

**Output:** `[1]`

### 76. <a href="https://leetcode.com/problems/find-median-from-data-stream/" target="_blank" rel="noopener noreferrer">Find Median from Data Stream</a>

The median is the middle value in an ordered integer list.

Design a data structure that supports the following operations:

- `addNum(num)`: Adds an integer to the data structure.
- `findMedian()`: Returns the median of all elements added so far.

If the number of elements is odd, return the middle element. If it is even, return the average of the two middle elements.

**Example 1:**

**Input:**

`addNum(1)`

`addNum(2)`

`findMedian()`

`addNum(3)`

`findMedian()`

**Output:**

`null, null, 1.5, null, 2.0`

**Explanation:**
- After adding `1` and `2`, the sorted list is `[1,2]`. Median = `(1 + 2) / 2 = 1.5`.
- After adding `3`, the sorted list is `[1,2,3]`. Median = `2`.

---

## Notes

- The list contains **76 entries and 75 unique questions**.
- `Merge K Sorted Lists` appears twice because it is commonly studied under both Linked List and Heap patterns.
- All question titles link to the official LeetCode problem pages.
- Examples are intended to illustrate the problem statements; consult LeetCode for the complete constraints and edge cases.
