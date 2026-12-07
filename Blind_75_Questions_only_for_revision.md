
# Blind 75 LeetCode – Java Interview Preparation

A collection of Blind 75-style LeetCode problems with simplified problem descriptions, sample inputs, and expected outputs.

## 1. Array

### 1. Two Sum
**Description:** Find the indices of two numbers whose sum equals the target.

**Input:**
```text
nums = [2, 7, 11, 15]
target = 9
```
**Output:**
```text
[0, 1]
```

### 2. Best Time to Buy and Sell Stock
**Description:** Find the maximum profit from buying once and selling later.

**Input:**
```text
prices = [7, 1, 5, 3, 6, 4]
```
**Output:**
```text
5
```

### 3. Contains Duplicate
**Description:** Determine whether an array contains duplicate elements.

**Input:**
```text
nums = [1, 2, 3, 1]
```
**Output:**
```text
true
```

### 4. Product of Array Except Self
**Description:** Return an array where each element is the product of all other elements. Do not use division.

**Input:**
```text
nums = [1, 2, 3, 4]
```
**Output:**
```text
[24, 12, 8, 6]
```

### 5. Maximum Subarray
**Description:** Find the maximum sum of a contiguous subarray.

**Input:**
```text
nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
```
**Output:**
```text
6
```

### 6. Maximum Product Subarray
**Description:** Find the maximum product of a contiguous subarray.

**Input:**
```text
nums = [2, 3, -2, 4]
```
**Output:**
```text
6
```

### 7. Find Minimum in Rotated Sorted Array
**Description:** Find the minimum element in a rotated sorted array.

**Input:**
```text
nums = [3, 4, 5, 1, 2]
```
**Output:**
```text
1
```

### 8. Search in Rotated Sorted Array
**Description:** Search for a target in a rotated sorted array. Return its index or -1.

**Input:**
```text
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0
```
**Output:**
```text
4
```

### 9. 3Sum
**Description:** Find all unique triplets whose sum equals zero.

**Input:**
```text
nums = [-1, 0, 1, 2, -1, -4]
```
**Output:**
```text
[[-1, -1, 2], [-1, 0, 1]]
```

### 10. Container With Most Water
**Description:** Find two vertical lines that can contain the maximum amount of water.

**Input:**
```text
height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
```
**Output:**
```text
49
```

## 2. Binary

### 11. Sum of Two Integers
**Description:** Calculate the sum without using + or - operators.

**Input:**
```text
a = 2
b = 3
```
**Output:**
```text
5
```

### 12. Number of 1 Bits
**Description:** Count the number of set bits in an integer.

**Input:**
```text
n = 11
```
**Output:**
```text
3
```

### 13. Counting Bits
**Description:** Return the number of set bits for every number from 0 to n.

**Input:**
```text
n = 5
```
**Output:**
```text
[0, 1, 1, 2, 1, 2]
```

### 14. Missing Number
**Description:** Find the missing number from an array containing distinct numbers from 0 to n.

**Input:**
```text
nums = [3, 0, 1]
```
**Output:**
```text
2
```

### 15. Reverse Bits
**Description:** Reverse the order of the 32 bits of an unsigned integer.

**Input:**
```text
n = 43261596
```
**Output:**
```text
964176192
```

## 3. Dynamic Programming

### 16. Climbing Stairs
**Description:** Count the number of ways to climb n stairs when you can take one or two steps.

**Input:**
```text
n = 3
```
**Output:**
```text
3
```

### 17. Coin Change
**Description:** Find the minimum number of coins required to make the given amount. Return -1 if impossible.

**Input:**
```text
coins = [1, 2, 5]
amount = 11
```
**Output:**
```text
3
```

### 18. Longest Increasing Subsequence
**Description:** Find the length of the longest strictly increasing subsequence.

**Input:**
```text
nums = [10, 9, 2, 5, 3, 7, 101, 18]
```
**Output:**
```text
4
```

### 19. Longest Common Subsequence
**Description:** Find the length of the longest common subsequence between two strings.

**Input:**
```text
text1 = "abcde"
text2 = "ace"
```
**Output:**
```text
3
```

### 20. Word Break Problem
**Description:** Determine whether a string can be segmented into words from a dictionary.

**Input:**
```text
s = "leetcode"
wordDict = ["leet", "code"]
```
**Output:**
```text
true
```

### 21. Combination Sum
**Description:** Find all unique combinations that add up to the target. Candidates can be reused.

**Input:**
```text
candidates = [2, 3, 6, 7]
target = 7
```
**Output:**
```text
[[2, 2, 3], [7]]
```

### 22. House Robber
**Description:** Find the maximum money that can be robbed without robbing adjacent houses.

**Input:**
```text
nums = [1, 2, 3, 1]
```
**Output:**
```text
4
```

### 23. House Robber II
**Description:** Find the maximum money that can be robbed when houses are arranged in a circle.

**Input:**
```text
nums = [2, 3, 2]
```
**Output:**
```text
3
```

### 24. Decode Ways
**Description:** Count the number of ways to decode a digit string where 1 maps to A and 26 maps to Z.

**Input:**
```text
s = "226"
```
**Output:**
```text
3
```

### 25. Unique Paths
**Description:** Count paths from the top-left to bottom-right of a grid, moving only right or down.

**Input:**
```text
m = 3
n = 7
```
**Output:**
```text
28
```

### 26. Jump Game
**Description:** Determine whether you can reach the last index using the maximum jump lengths.

**Input:**
```text
nums = [2, 3, 1, 1, 4]
```
**Output:**
```text
true
```

## 4. Graph

### 27. Clone Graph
**Description:** Create a deep copy of a connected undirected graph.

**Input:**
```text
adjList = [[2, 4], [1, 3], [2, 4], [1, 3]]
```
**Output:**
```text
[[2, 4], [1, 3], [2, 4], [1, 3]]
```

### 28. Course Schedule
**Description:** Determine whether all courses can be completed given their prerequisites.

**Input:**
```text
numCourses = 2
prerequisites = [[1, 0]]
```
**Output:**
```text
true
```

### 29. Pacific Atlantic Water Flow
**Description:** Find all cells from which water can flow to both the Pacific and Atlantic oceans.

**Input:**
```text
heights = [
 [1, 2, 2, 3],
 [3, 2, 3, 4],
 [2, 4, 5, 3],
 [6, 7, 1, 4]
]
```
**Output:**
```text
A list of [row, column] coordinates
```

### 30. Number of Islands
**Description:** Count the number of islands in a grid of land and water.

**Input:**
```text
grid = [
 ["1","1","0","0"],
 ["1","1","0","0"],
 ["0","0","1","0"],
 ["0","0","0","1"]
]
```
**Output:**
```text
3
```

### 31. Longest Consecutive Sequence
**Description:** Find the length of the longest sequence of consecutive integers.

**Input:**
```text
nums = [100, 4, 200, 1, 3, 2]
```
**Output:**
```text
4
```

### 32. Alien Dictionary (Premium)
**Description:** Determine the character ordering of an unknown alphabet from a sorted list of words.

**Input:**
```text
words = ["wrt", "wrf", "er", "ett", "rftt"]
```
**Output:**
```text
"wertf"
```

### 33. Graph Valid Tree (Premium)
**Description:** Determine whether an undirected graph is connected and contains no cycles.

**Input:**
```text
n = 5
edges = [[0,1], [0,2], [0,3], [1,4]]
```
**Output:**
```text
true
```

### 34. Number of Connected Components (Premium)
**Description:** Count the connected components in an undirected graph.

**Input:**
```text
n = 5
edges = [[0,1], [1,2], [3,4]]
```
**Output:**
```text
2
```

## 5. Interval

### 35. Insert Interval
**Description:** Insert an interval into sorted non-overlapping intervals and merge overlaps.

**Input:**
```text
intervals = [[1,3], [6,9]]
newInterval = [2,5]
```
**Output:**
```text
[[1,5], [6,9]]
```

### 36. Merge Intervals
**Description:** Merge all overlapping intervals.

**Input:**
```text
intervals = [[1,3], [2,6], [8,10], [15,18]]
```
**Output:**
```text
[[1,6], [8,10], [15,18]]
```

### 37. Non-overlapping Intervals
**Description:** Find the minimum number of intervals to remove to eliminate all overlaps.

**Input:**
```text
intervals = [[1,2], [2,3], [3,4], [1,3]]
```
**Output:**
```text
1
```

### 38. Meeting Rooms (Premium)
**Description:** Determine whether a person can attend all meetings without scheduling conflicts.

**Input:**
```text
intervals = [[0,30], [5,10], [15,20]]
```
**Output:**
```text
false
```

### 39. Meeting Rooms II (Premium)
**Description:** Find the minimum number of conference rooms required for all meetings.

**Input:**
```text
intervals = [[0,30], [5,10], [15,20]]
```
**Output:**
```text
2
```

## 6. Linked List

### 40. Reverse a Linked List
**Description:** Reverse a singly linked list.

**Input:**
```text
head = [1, 2, 3, 4, 5]
```
**Output:**
```text
[5, 4, 3, 2, 1]
```

### 41. Detect Cycle in a Linked List
**Description:** Determine whether a linked list contains a cycle.

**Input:**
```text
head = [3, 2, 0, -4]
pos = 1
```
**Output:**
```text
true
```

### 42. Merge Two Sorted Lists
**Description:** Merge two sorted linked lists into one sorted linked list.

**Input:**
```text
list1 = [1, 2, 4]
list2 = [1, 3, 4]
```
**Output:**
```text
[1, 1, 2, 3, 4, 4]
```

### 43. Merge K Sorted Lists
**Description:** Merge k sorted linked lists into one sorted linked list.

**Input:**
```text
lists = [[1, 4, 5], [1, 3, 4], [2, 6]]
```
**Output:**
```text
[1, 1, 2, 3, 4, 4, 5, 6]
```

### 44. Remove Nth Node From End Of List
**Description:** Remove the nth node from the end of a linked list.

**Input:**
```text
head = [1, 2, 3, 4, 5]
n = 2
```
**Output:**
```text
[1, 2, 3, 5]
```

### 45. Reorder List
**Description:** Reorder the list by alternating nodes from the beginning and end.

**Input:**
```text
head = [1, 2, 3, 4, 5]
```
**Output:**
```text
[1, 5, 2, 4, 3]
```

## 7. Matrix

### 46. Set Matrix Zeroes
**Description:** If a cell is zero, set its entire row and column to zero.

**Input:**
```text
matrix = [
 [1, 1, 1],
 [1, 0, 1],
 [1, 1, 1]
]
```
**Output:**
```text
[
 [1, 0, 1],
 [0, 0, 0],
 [1, 0, 1]
]
```

### 47. Spiral Matrix
**Description:** Return all matrix elements in spiral order.

**Input:**
```text
matrix = [
 [1, 2, 3],
 [4, 5, 6],
 [7, 8, 9]
]
```
**Output:**
```text
[1, 2, 3, 6, 9, 8, 7, 4, 5]
```

### 48. Rotate Image
**Description:** Rotate an n x n matrix 90 degrees clockwise in place.

**Input:**
```text
matrix = [
 [1, 2, 3],
 [4, 5, 6],
 [7, 8, 9]
]
```
**Output:**
```text
[
 [7, 4, 1],
 [8, 5, 2],
 [9, 6, 3]
]
```

### 49. Word Search
**Description:** Determine whether a word exists in a grid using adjacent horizontal or vertical cells. A cell cannot be reused.

**Input:**
```text
board = [
 ["A","B","C","E"],
 ["S","F","C","S"],
 ["A","D","E","E"]
]
word = "ABCCED"
```
**Output:**
```text
true
```

## 8. String

### 50. Longest Substring Without Repeating Characters
**Description:** Find the length of the longest substring without repeated characters.

**Input:**
```text
s = "abcabcbb"
```
**Output:**
```text
3
```

### 51. Longest Repeating Character Replacement
**Description:** Find the longest substring that can contain one repeated character after at most k replacements.

**Input:**
```text
s = "AABABBA"
k = 1
```
**Output:**
```text
4
```

### 52. Minimum Window Substring
**Description:** Find the smallest substring of s containing every character of t, including duplicates.

**Input:**
```text
s = "ADOBECODEBANC"
t = "ABC"
```
**Output:**
```text
"BANC"
```

### 53. Valid Anagram
**Description:** Determine whether two strings contain the same characters with identical frequencies.

**Input:**
```text
s = "anagram"
t = "nagaram"
```
**Output:**
```text
true
```

### 54. Group Anagrams
**Description:** Group strings that are anagrams of one another.

**Input:**
```text
strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
```
**Output:**
```text
[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
```

### 55. Valid Parentheses
**Description:** Determine whether brackets are correctly matched and nested.

**Input:**
```text
s = "()[]{}"
```
**Output:**
```text
true
```

### 56. Valid Palindrome
**Description:** Determine whether a string is a palindrome after ignoring non-alphanumeric characters and case.

**Input:**
```text
s = "A man, a plan, a canal: Panama"
```
**Output:**
```text
true
```

### 57. Longest Palindromic Substring
**Description:** Find the longest contiguous substring that reads the same forward and backward.

**Input:**
```text
s = "babad"
```
**Output:**
```text
"bab"
```

### 58. Palindromic Substrings
**Description:** Count all palindromic substrings. Different positions count separately.

**Input:**
```text
s = "aaa"
```
**Output:**
```text
6
```

### 59. Encode and Decode Strings (Premium)
**Description:** Design functions to encode an array of strings into one string and decode it back without losing information.

**Input:**
```text
strs = ["Hello", "World"]
```
**Output:**
```text
["Hello", "World"]
```

## 9. Tree

### 60. Maximum Depth of Binary Tree
**Description:** Find the number of nodes along the longest root-to-leaf path.

**Input:**
```text
root = [3, 9, 20, null, null, 15, 7]
```
**Output:**
```text
3
```

### 61. Same Tree
**Description:** Determine whether two trees have identical structure and node values.

**Input:**
```text
p = [1, 2, 3]
q = [1, 2, 3]
```
**Output:**
```text
true
```

### 62. Invert / Flip Binary Tree
**Description:** Swap the left and right child of every node.

**Input:**
```text
root = [4, 2, 7, 1, 3, 6, 9]
```
**Output:**
```text
[4, 7, 2, 9, 6, 3, 1]
```

### 63. Binary Tree Maximum Path Sum
**Description:** Find the maximum sum of any path in a binary tree.

**Input:**
```text
root = [1, 2, 3]
```
**Output:**
```text
6
```

### 64. Binary Tree Level Order Traversal
**Description:** Return node values level by level from left to right.

**Input:**
```text
root = [3, 9, 20, null, null, 15, 7]
```
**Output:**
```text
[[3], [9, 20], [15, 7]]
```

### 65. Serialize and Deserialize Binary Tree
**Description:** Convert a binary tree into a string and reconstruct the original tree from it.

**Input:**
```text
root = [1, 2, 3, null, null, 4, 5]
```
**Output:**
```text
[1, 2, 3, null, null, 4, 5]
```

### 66. Subtree of Another Tree
**Description:** Determine whether one tree exists as a complete subtree inside another.

**Input:**
```text
root = [3, 4, 5, 1, 2]
subRoot = [4, 1, 2]
```
**Output:**
```text
true
```

### 67. Construct Binary Tree from Preorder and Inorder Traversal
**Description:** Reconstruct a binary tree from preorder and inorder traversal arrays with unique values.

**Input:**
```text
preorder = [3, 9, 20, 15, 7]
inorder = [9, 3, 15, 20, 7]
```
**Output:**
```text
[3, 9, 20, null, null, 15, 7]
```

### 68. Validate Binary Search Tree
**Description:** Determine whether a binary tree satisfies BST ordering rules.

**Input:**
```text
root = [2, 1, 3]
```
**Output:**
```text
true
```

### 69. Kth Smallest Element in a BST
**Description:** Find the kth smallest value in a Binary Search Tree.

**Input:**
```text
root = [3, 1, 4, null, 2]
k = 1
```
**Output:**
```text
1
```

### 70. Lowest Common Ancestor of BST
**Description:** Find the lowest node in a BST whose subtree contains both given nodes.

**Input:**
```text
root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5]
p = 2
q = 8
```
**Output:**
```text
6
```

### 71. Implement Trie (Prefix Tree)
**Description:** Implement a Trie supporting insert, search, and startsWith operations.

**Input:**
```text
insert("apple")
search("apple")
search("app")
startsWith("app")
insert("app")
search("app")
```
**Output:**
```text
null
true
false
true
null
true
```

### 72. Add and Search Word
**Description:** Implement a word dictionary supporting addWord and search. The dot character matches any one character.

**Input:**
```text
addWord("bad")
addWord("dad")
addWord("mad")
search("pad")
search("bad")
search(".ad")
search("b..")
```
**Output:**
```text
false
true
true
true
```

### 73. Word Search II
**Description:** Find all words from a dictionary that can be formed by adjacent horizontal or vertical cells in a character board. A cell cannot be reused within one word.

**Input:**
```text
board = [
 ["o","a","a","n"],
 ["e","t","a","e"],
 ["i","h","k","r"],
 ["i","f","l","v"]
]
words = ["oath", "pea", "eat", "rain"]
```
**Output:**
```text
["eat", "oath"]
```

## 10. Heap

### 74. Merge K Sorted Lists
**Description:** Merge k sorted linked lists into one sorted linked list.

**Input:**
```text
lists = [[1, 4, 5], [1, 3, 4], [2, 6]]
```
**Output:**
```text
[1, 1, 2, 3, 4, 4, 5, 6]
```

### 75. Top K Frequent Elements
**Description:** Return the k most frequently occurring elements in an array.

**Input:**
```text
nums = [1, 1, 1, 2, 2, 3]
k = 2
```
**Output:**
```text
[1, 2]
```

### 76. Find Median from Data Stream
**Description:** Design a data structure supporting addNum and findMedian operations.

**Input:**
```text
addNum(1)
addNum(2)
findMedian()
addNum(3)
findMedian()
```
**Output:**
```text
1.5
2.0
```

---

## Practice Checklist

For every problem:

- [ ] Understand the problem without looking at the solution.
- [ ] Identify the algorithm or pattern.
- [ ] Write the Java solution independently.
- [ ] Test the sample input.
- [ ] Test edge cases.
- [ ] Explain time and space complexity.
- [ ] Revise after 1 day, 3 days, and 7 days.

## Notes

- Problem descriptions are simplified paraphrases, not official LeetCode statements.
- Some problems are LeetCode Premium.
- Merge K Sorted Lists appears twice in the original categorization.
- Some problems may have multiple valid outputs.
