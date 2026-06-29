# 🃏 Blind 75 — Flashcard Quick Revision Guide

> **Purpose:** Last-minute interview revision. Each card = Pattern → Key Insight → Template → Gotchas.

---

## Table of Contents

- [Arrays & Hashing](#-arrays--hashing)
- [Two Pointers](#-two-pointers)
- [Sliding Window](#-sliding-window)
- [Binary Search](#-binary-search)
- [Bit Manipulation](#-bit-manipulation)
- [Dynamic Programming](#-dynamic-programming)
- [Graphs](#-graphs)
- [Intervals](#-intervals)
- [Linked Lists](#-linked-lists)
- [Matrix](#-matrix)
- [Strings](#-strings)
- [Trees](#-trees)
- [Tries](#-tries)
- [Heap / Priority Queue](#-heap--priority-queue)
- [Master Cheat Card](#-master-cheat-card--pattern-recognition)
- [Quick Complexity Reference](#-quick-complexity-reference)
- [30-Second Recall Drill](#-30-second-recall-drill)

---

## 🏷️ Arrays & Hashing

---

### Card #1: Two Sum

| | |
|---|---|
| **Pattern** | HashMap Complement |
| **Key Insight** | Store seen numbers. For each num, check if `target - num` exists. |
| **Template** | `map.containsKey(target - nums[i])` → return indices |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Don't use same element twice. Map stores `value → index`. |
| **One-liner** | *"Look for what you need, store what you've seen."* |

---

### Card #2: Best Time to Buy & Sell Stock

| | |
|---|---|
| **Pattern** | Track Min + Max Diff |
| **Key Insight** | Track minimum price so far. At each day: `profit = price - minSoFar`. |
| **Template** | `minSoFar = min(minSoFar, price); max = max(max, price - minSoFar)` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Must buy BEFORE selling. Initialize minSoFar = prices[0]. |
| **One-liner** | *"Track the valley, measure peak from valley."* |

---

### Card #3: Contains Duplicate

| | |
|---|---|
| **Pattern** | HashSet Detection |
| **Key Insight** | `Set.add()` returns false if duplicate. |
| **Template** | `if (!set.add(num)) return true;` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | None — simplest problem. |
| **One-liner** | *"Set add fails = duplicate."* |

---

### Card #4: Product of Array Except Self

| | |
|---|---|
| **Pattern** | Prefix × Suffix |
| **Key Insight** | `result[i] = product of everything left × product of everything right` |
| **Template** | Build prefix[] left→right, suffix[] right→left, multiply them. |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | No division allowed. Can optimize to O(1) space with running suffix. |
| **One-liner** | *"Left products meet right products at each index."* |

---

### Card #5: Maximum Subarray (Kadane's)

| | |
|---|---|
| **Pattern** | Kadane's Algorithm |
| **Key Insight** | At each element: extend current subarray or restart here. |
| **Template** | `currSum = max(currSum + num, num); maxSum = max(maxSum, currSum)` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Initialize maxSum to Integer.MIN_VALUE (handles all negatives). |
| **One-liner** | *"Extend or restart — never carry negative baggage."* |

---

### Card #6: Maximum Product Subarray

| | |
|---|---|
| **Pattern** | Prefix-Suffix Product |
| **Key Insight** | Negative × Negative = Positive. Scan from BOTH ends. Reset on zero. |
| **Template** | `prefix *= nums[i]; suffix *= nums[n-1-i]; reset if 0` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Zeros reset product to 1. Odd negatives handled by dual direction. |
| **One-liner** | *"Two directions catch all negative pairings."* |

---

### Card #7: Longest Consecutive Sequence

| | |
|---|---|
| **Pattern** | HashSet + Sequence Start |
| **Key Insight** | Only start counting from sequence beginnings (`num-1` NOT in set). |
| **Template** | `if (!set.contains(num-1)) { count while set.contains(num+1) }` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Must use Set for iteration (not array) to avoid duplicates. |
| **One-liner** | *"Only start from the beginning — no predecessor means start here."* |

---

### Card #8: Valid Anagram

| | |
|---|---|
| **Pattern** | Frequency Array |
| **Key Insight** | +1 for s chars, -1 for t chars. All zeros = anagram. |
| **Template** | `freq[s.charAt(i)-'a']++; freq[t.charAt(i)-'a']--; check all 0` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Check lengths first for early exit. |
| **One-liner** | *"Increment-decrement, all zeros means match."* |

---

### Card #9: Group Anagrams

| | |
|---|---|
| **Pattern** | Sort as Key + HashMap Grouping |
| **Key Insight** | Anagrams have same sorted characters. Use sorted string as map key. |
| **Template** | `key = sort(word); map.get(key).add(word)` |
| **TC / SC** | O(n × k log k) / O(nk) |
| **Gotcha** | Alternative: use char frequency as key for O(nk). |
| **One-liner** | *"Same letters sorted = same group."* |

---

### Card #10: Top K Frequent Elements

| | |
|---|---|
| **Pattern** | HashMap + Min-Heap of size K |
| **Key Insight** | Count freq, keep heap of size k (evict least frequent). |
| **Template** | `heap.add(num); if (heap.size() > k) heap.poll()` |
| **TC / SC** | O(n log k) / O(n) |
| **Gotcha** | Min-heap (not max-heap) — we evict the smallest frequency. |
| **One-liner** | *"Count, heap-k, evict the weakest."* |

---

### Card #11: Encode & Decode Strings

| | |
|---|---|
| **Pattern** | Length Prefix Protocol |
| **Key Insight** | `length + '#' + string` — unambiguous since we know exactly how many chars to read. |
| **Template** | Encode: `len#str`. Decode: find '#', parse length, extract substring. |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Works with ANY characters in strings (even '#' or digits). |
| **One-liner** | *"Length tells you exactly where to stop reading."* |

---

## 🏷️ Two Pointers

---

### Card #12: Three Sum

| | |
|---|---|
| **Pattern** | Sort + Fix One + Two Pointers |
| **Key Insight** | Sort array. Fix i, two pointers l/r find complement. Skip duplicates at ALL levels. |
| **Template** | `sort; for i: l=i+1, r=end; sum<0→l++; sum>0→r--; sum==0→add+skip dups` |
| **TC / SC** | O(n²) / O(1) |
| **Gotcha** | Skip duplicates for i, l, AND r. `i > 0 && nums[i] == nums[i-1]` |
| **One-liner** | *"Sort, fix one, two-pointer the rest, skip all duplicates."* |

---

### Card #13: Container With Most Water

| | |
|---|---|
| **Pattern** | Greedy Two Pointers from Edges |
| **Key Insight** | Start widest. Move the SHORTER wall inward (it's the bottleneck). |
| **Template** | `area = min(h[l],h[r]) × (r-l); if h[l]<h[r] l++ else r--` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Moving the taller wall can never help (width decreases, height capped by shorter). |
| **One-liner** | *"Move the shorter wall — it limits the water."* |

---

### Card #14: Valid Palindrome

| | |
|---|---|
| **Pattern** | Two Pointers + Skip Non-Alphanumeric |
| **Key Insight** | Compare from edges, skip junk characters, case-insensitive. |
| **Template** | `while(!isLetterOrDigit) skip; compare toLowerCase` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Use `Character.isLetterOrDigit()` — digits count! |
| **One-liner** | *"Edges inward, skip junk, compare lowercase."* |

---

## 🏷️ Sliding Window

---

### Card #15: Longest Substring Without Repeating

| | |
|---|---|
| **Pattern** | Expand/Shrink Window + HashSet |
| **Key Insight** | Expand right. On duplicate, shrink left until no repeat. |
| **Template** | `while(set.contains(r)) { remove(l); l++ }; add(r); max=r-l+1` |
| **TC / SC** | O(n) / O(min(n,26)) |
| **Gotcha** | Shrink loop (not just one step) — may need to remove multiple chars. |
| **One-liner** | *"Expand right, shrink left on collision."* |

---

### Card #16: Longest Repeating Character Replacement

| | |
|---|---|
| **Pattern** | Sliding Window + Max Frequency |
| **Key Insight** | Window valid when `windowSize - maxFreq ≤ k`. Shrink when invalid. |
| **Template** | `if (r-l+1) - maxFreq > k → shrink left` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | maxFreq doesn't need to decrease — window only grows or stays same size. |
| **One-liner** | *"Window invalid when chars-to-replace exceeds k."* |

---

### Card #17: Minimum Window Substring

| | |
|---|---|
| **Pattern** | Expand to Satisfy, Shrink to Minimize |
| **Key Insight** | Expand right until all t chars covered. Shrink left to find minimum. Track `required` counter. |
| **Template** | `expand → if(tFreq[r]>0) required--; shrink while required==0` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Use int[128] not HashMap for speed. `required` tracks outstanding chars. |
| **One-liner** | *"Expand to satisfy, shrink to minimize, track outstanding count."* |

---

## 🏷️ Binary Search

---

### Card #18: Find Min in Rotated Sorted Array

| | |
|---|---|
| **Pattern** | Modified Binary Search |
| **Key Insight** | Compare mid with right. `mid < right` → min is left/mid. `mid > right` → min is right. |
| **Template** | `if nums[mid] < nums[right]: right=mid; else left=mid+1` |
| **TC / SC** | O(log n) / O(1) |
| **Gotcha** | Use `left < right` (not ≤). Return `nums[left]`. Right = mid (not mid-1). |
| **One-liner** | *"Compare mid vs right to find rotation point."* |

---

### Card #19: Search in Rotated Sorted Array

| | |
|---|---|
| **Pattern** | Find Sorted Half + Target Check |
| **Key Insight** | One half is always sorted. Check if target is in sorted range, go there or opposite. |
| **Template** | `if left sorted: target in [left,mid)? go left : go right. Else vice versa.` |
| **TC / SC** | O(log n) / O(1) |
| **Gotcha** | Use `nums[left] <= nums[mid]` (≤ handles 2-element case). |
| **One-liner** | *"Find sorted half, check if target is there, go accordingly."* |

---

## 🏷️ Bit Manipulation

---

### Card #20: Sum of Two Integers

| | |
|---|---|
| **Pattern** | XOR + AND + Shift |
| **Key Insight** | XOR = sum without carry. AND<<1 = carry. Repeat until no carry. |
| **Template** | `while(b!=0) { carry=(a&b)<<1; a=a^b; b=carry }` |
| **TC / SC** | O(1) / O(1) |
| **Gotcha** | Works for negative numbers too (two's complement). Max 32 iterations. |
| **One-liner** | *"XOR sums, AND carries, loop until done."* |

---

### Card #21: Number of 1 Bits

| | |
|---|---|
| **Pattern** | Bit Extraction |
| **Key Insight** | `n & 1` gets last bit. Right shift to process next. |
| **Template** | `while(n!=0) { count += n&1; n >>= 1 }` |
| **TC / SC** | O(1) / O(1) |
| **Gotcha** | Alternative: `n & (n-1)` clears lowest set bit (fewer iterations). |
| **One-liner** | *"AND with 1, shift right, repeat 32 times."* |

---

### Card #22: Counting Bits

| | |
|---|---|
| **Pattern** | DP on Bits |
| **Key Insight** | `bits(i) = bits(i/2) + lastBit(i)` → `res[i] = res[i>>1] + (i&1)` |
| **Template** | `for(i=1..n): res[i] = res[i>>1] + (i&1)` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Start from i=1 (res[0]=0 is base case). |
| **One-liner** | *"Remove last bit (already solved) + add last bit back."* |

---

### Card #23: Missing Number

| | |
|---|---|
| **Pattern** | Math (Gauss Formula) |
| **Key Insight** | Expected sum - actual sum = missing number. |
| **Template** | `n*(n+1)/2 - sum(nums)` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Alternative: XOR all indices and values (handles overflow better). |
| **One-liner** | *"Expected minus actual = missing."* |

---

### Card #24: Reverse Bits

| | |
|---|---|
| **Pattern** | Bit-by-Bit Construction |
| **Key Insight** | Extract last bit of n, build result from left. 32 iterations. |
| **Template** | `for 32 times: res<<=1; res\|=(n&1); n>>=1` |
| **TC / SC** | O(1) / O(1) |
| **Gotcha** | Must do exactly 32 iterations (leading zeros matter). |
| **One-liner** | *"Shift result left, OR with n's last bit, shift n right."* |

---

## 🏷️ Dynamic Programming

---

### Card #25: Climbing Stairs

| | |
|---|---|
| **Pattern** | Fibonacci |
| **Key Insight** | `ways(n) = ways(n-1) + ways(n-2)` — reach from 1 step back or 2 steps back. |
| **Template** | `curr = prev1 + prev2; shift both` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Base cases: ways(0)=1, ways(1)=1. |
| **One-liner** | *"Pure Fibonacci."* |

---

### Card #26: Coin Change

| | |
|---|---|
| **Pattern** | Unbounded Knapsack (Min) |
| **Key Insight** | `dp[amt] = min over all coins of (1 + dp[amt - coin])` |
| **Template** | `for amt 1→amount: for coin: if coin≤amt: dp[amt]=min(dp[amt], 1+dp[amt-coin])` |
| **TC / SC** | O(amount × coins) / O(amount) |
| **Gotcha** | Init dp with `amount+1` (impossible sentinel). Check `dp[amount] == amount+1 → -1`. |
| **One-liner** | *"For each amount, try each coin, take minimum."* |

---

### Card #27: Longest Increasing Subsequence

| | |
|---|---|
| **Pattern** | 1D DP with Inner Loop |
| **Key Insight** | `dp[i] = max(dp[j] + 1)` for all j < i where `nums[j] < nums[i]`. |
| **Template** | `for i: for j<i: if nums[j]<nums[i]: dp[i]=max(dp[i], 1+dp[j])` |
| **TC / SC** | O(n²) / O(n) |
| **Gotcha** | Init all dp[i]=1 (each element alone). O(n log n) exists with patience sort. |
| **One-liner** | *"For each element, find best preceding subsequence to extend."* |

---

### Card #28: Longest Common Subsequence

| | |
|---|---|
| **Pattern** | 2D DP on Strings |
| **Key Insight** | Match → `1 + diagonal`. No match → `max(top, left)`. |
| **Template** | `if chars match: dp[i][j]=1+dp[i-1][j-1]; else max(dp[i-1][j], dp[i][j-1])` |
| **TC / SC** | O(m×n) / O(m×n) |
| **Gotcha** | Extra row/col for empty string base case (all zeros). |
| **One-liner** | *"Match = diagonal+1, mismatch = max(skip either)."* |

---

### Card #29: Word Break

| | |
|---|---|
| **Pattern** | 1D DP with Substring Check |
| **Key Insight** | `dp[i] = true` if any j exists where `dp[j]=true AND s[j..i] in dict`. |
| **Template** | `for i: for j<i: if dp[j] && dict.contains(s[j..i]): dp[i]=true` |
| **TC / SC** | O(n² × k) / O(n) |
| **Gotcha** | Use HashSet for dict for O(1) lookup. dp[0]=true (empty string). |
| **One-liner** | *"Can I split here such that left is valid and right is a word?"* |

---

### Card #30: Combination Sum IV

| | |
|---|---|
| **Pattern** | Unbounded Knapsack (Count, Order Matters) |
| **Key Insight** | Like Coin Change but counting permutations. Outer: amounts, Inner: nums. |
| **Template** | `for i 1→target: for num: if num≤i: dp[i]+=dp[i-num]` |
| **TC / SC** | O(target × n) / O(target) |
| **Gotcha** | Order of loops matters! Outer=amounts gives permutations; outer=items gives combinations. |
| **One-liner** | *"Outer amounts, inner items = permutation count."* |

---

### Card #31: House Robber

| | |
|---|---|
| **Pattern** | Linear DP (Take or Skip) |
| **Key Insight** | `curr = max(prev2 + nums[i], prev1)` — rob this house or skip. |
| **Template** | `curr = max(prev2+nums[i], prev1); shift` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Only need two previous values (space optimization). |
| **One-liner** | *"Rob (skip one) or skip (take previous best)."* |

---

### Card #32: House Robber II (Circular)

| | |
|---|---|
| **Pattern** | Two Linear Passes |
| **Key Insight** | First and last are neighbors. Solve [0..n-2] and [1..n-1], take max. |
| **Template** | `max(rob(0,n-2), rob(1,n-1))` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Handle n==1 separately. |
| **One-liner** | *"Circle = two linear problems, exclude first or last."* |

---

### Card #33: Decode Ways

| | |
|---|---|
| **Pattern** | Fibonacci-like DP with Conditions |
| **Key Insight** | Single digit valid (1-9) → `+dp[i-1]`. Two digits valid (10-26) → `+dp[i-2]`. |
| **Template** | `if oneDigit≥1: dp[i]+=dp[i-1]; if 10≤twoDigit≤26: dp[i]+=dp[i-2]` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | '0' alone is invalid. dp[1] = (s[0]=='0') ? 0 : 1. |
| **One-liner** | *"One-char decode + two-char decode at each position."* |

---

### Card #34: Unique Paths

| | |
|---|---|
| **Pattern** | Grid DP |
| **Key Insight** | `dp[i][j] = dp[i-1][j] + dp[i][j-1]`. Edges = 1. |
| **Template** | `if edge: 1; else: top + left` |
| **TC / SC** | O(m×n) / O(m×n) |
| **Gotcha** | Can optimize to O(n) space with single row. |
| **One-liner** | *"Each cell = sum of ways from above and left."* |

---

### Card #35: Jump Game

| | |
|---|---|
| **Pattern** | Greedy Max Reach |
| **Key Insight** | Track farthest reachable index. If current index > maxReach, stuck. |
| **Template** | `if i > maxReach: false; maxReach = max(maxReach, i+nums[i])` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | It's greedy, not DP! |
| **One-liner** | *"Can I reach here? If yes, how far can I go from here?"* |

---

## 🏷️ Graphs

---

### Card #36: Clone Graph

| | |
|---|---|
| **Pattern** | DFS + HashMap (Old → Clone) |
| **Key Insight** | Map original→clone. If already cloned, return it. Else create & recurse neighbors. |
| **Template** | `if map.has(node) return map.get; else clone, map.put, recurse neighbors` |
| **TC / SC** | O(V+E) / O(V) |
| **Gotcha** | Must put in map BEFORE recursing neighbors (handles cycles). |
| **One-liner** | *"Map old→new, clone neighbors recursively, map prevents revisits."* |

---

### Card #37: Course Schedule

| | |
|---|---|
| **Pattern** | Topological Sort (Kahn's BFS) |
| **Key Insight** | Build graph + indegree. BFS from indegree-0 nodes. If all processed → no cycle. |
| **Template** | `queue indegree==0; poll→count++→reduce neighbors→add if indegree==0` |
| **TC / SC** | O(V+E) / O(V+E) |
| **Gotcha** | `count == numCourses` means no cycle. Otherwise cycle exists. |
| **One-liner** | *"Kahn's: start with no-prereq courses, unlock dependents."* |

---

### Card #38: Number of Islands

| | |
|---|---|
| **Pattern** | DFS Flood Fill |
| **Key Insight** | Find '1' → count++ → DFS sink entire island to '0'. |
| **Template** | `if grid[i][j]=='1': count++; dfs sinks connected 1s to 0` |
| **TC / SC** | O(m×n) / O(m×n) stack |
| **Gotcha** | Modifies input. If not allowed, use visited array. |
| **One-liner** | *"Find land, count it, sink the whole island."* |

---

### Card #39: Pacific Atlantic Water Flow

| | |
|---|---|
| **Pattern** | Reverse DFS from Borders |
| **Key Insight** | DFS uphill from ocean borders. Answer = cells reachable from BOTH oceans. |
| **Template** | `DFS from Pacific edges; DFS from Atlantic edges; intersect` |
| **TC / SC** | O(m×n) / O(m×n) |
| **Gotcha** | Go UPHILL (reverse direction). Use `prevHeight` check `≥` not `>`. |
| **One-liner** | *"From ocean go uphill. Both oceans reach you? You're the answer."* |

---

### Card #40: Valid Tree

| | |
|---|---|
| **Pattern** | DFS Cycle Detection + Connectivity |
| **Key Insight** | Tree = no cycle + all connected. DFS with parent tracking. |
| **Template** | `dfs(node, parent): if visited→false(cycle); skip parent edge; recurse` |
| **TC / SC** | O(V+E) / O(V+E) |
| **Gotcha** | Quick check: tree has exactly n-1 edges. Skip parent in undirected graph. |
| **One-liner** | *"No cycle (DFS) + all visited (connected) = tree."* |

---

### Card #41: Count Connected Components

| | |
|---|---|
| **Pattern** | DFS from each unvisited node |
| **Key Insight** | Each DFS from unvisited node = one component. Count DFS calls. |
| **Template** | `for each node: if !visited: dfs(node); count++` |
| **TC / SC** | O(V+E) / O(V+E) |
| **Gotcha** | Alternative: Union-Find for O(α(n)) per operation. |
| **One-liner** | *"Each new DFS start = one new component."* |

---

### Card #42: Alien Dictionary

| | |
|---|---|
| **Pattern** | Build Graph from Comparisons + Topo Sort |
| **Key Insight** | Compare adjacent words for first difference → edge. Topo sort gives order. |
| **Template** | `compare pairs → edges; Kahn's BFS; if not all chars → "" (cycle)` |
| **TC / SC** | O(C) / O(V+E) |
| **Gotcha** | "abc" before "ab" = INVALID. Only first char difference matters per pair. |
| **One-liner** | *"Adjacent word comparison → edges → topological order."* |

---

## 🏷️ Intervals

---

### Card #43: Insert Interval

| | |
|---|---|
| **Pattern** | Three-Phase Linear Scan |
| **Key Insight** | Before (no overlap) → Merge (overlap) → After (no overlap). |
| **Template** | `while end<newStart: add; while start≤newEnd: merge; add merged; add rest` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Merge phase: `newStart = min, newEnd = max`. |
| **One-liner** | *"Add before, merge overlapping, add after."* |

---

### Card #44: Merge Intervals

| | |
|---|---|
| **Pattern** | Sort + Extend End |
| **Key Insight** | Sort by start. If current overlaps previous → extend end. Else new group. |
| **Template** | `sort by start; if curr[1]≥next[0]: curr[1]=max(curr[1],next[1])` |
| **TC / SC** | O(n log n) / O(n) |
| **Gotcha** | Extend END not start (start already sorted). Modify in-place in result list. |
| **One-liner** | *"Sort by start, extend end on overlap, new group otherwise."* |

---

### Card #45: Non-Overlapping Intervals (Min Removals)

| | |
|---|---|
| **Pattern** | Greedy — Sort by End Time |
| **Key Insight** | Keep intervals that end earliest (greedy). Count kept. Removed = total - kept. |
| **Template** | `sort by end; if prevEnd ≤ currStart: keep(count++), update end` |
| **TC / SC** | O(n log n) / O(1) |
| **Gotcha** | Sort by END (not start). Greedy: earliest end = most room for future. |
| **One-liner** | *"Keep earliest-ending, remove the rest."* |

---

### Card #46: Meeting Rooms (Can Attend All)

| | |
|---|---|
| **Pattern** | Sort + Overlap Check |
| **Key Insight** | Sort by start. If any `prev.end > curr.start` → conflict. |
| **Template** | `sort by start; if prev[1] > curr[0]: false` |
| **TC / SC** | O(n log n) / O(1) |
| **Gotcha** | Strictly greater (not ≥) for overlap — end exactly at start is OK. |
| **One-liner** | *"Sort, check adjacent pairs for overlap."* |

---

### Card #47: Meeting Rooms II (Min Rooms)

| | |
|---|---|
| **Pattern** | Sweep Line (Sort Starts & Ends) |
| **Key Insight** | Sort starts and ends separately. Sweep: start → +1 room, end → -1. Track max. |
| **Template** | `if start[s]<end[e]: count++,s++; else count--,e++; max=max(max,count)` |
| **TC / SC** | O(n log n) / O(n) |
| **Gotcha** | Separate sorting of starts and ends is KEY insight. Alternative: min-heap of end times. |
| **One-liner** | *"Sweep events: start=+room, end=-room, track peak."* |

---

## 🏷️ Linked Lists

---

### Card #48: Reverse Linked List

| | |
|---|---|
| **Pattern** | Iterative Pointer Reversal |
| **Key Insight** | Save next, flip pointer, advance prev and head. |
| **Template** | `next=head.next; head.next=prev; prev=head; head=next` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Return `prev` (not head — head is null at end). |
| **One-liner** | *"Save, flip, advance — return prev."* |

---

### Card #49: Linked List Cycle

| | |
|---|---|
| **Pattern** | Floyd's Slow/Fast Pointers |
| **Key Insight** | Slow=1 step, Fast=2 steps. If they meet → cycle. |
| **Template** | `while fast&&fast.next: slow=next; fast=next.next; if same→true` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Check `fast != null && fast.next != null` before moving. |
| **One-liner** | *"Tortoise and Hare meet in a cycle."* |

---

### Card #50: Merge Two Sorted Lists

| | |
|---|---|
| **Pattern** | Dummy Node + Compare Heads |
| **Key Insight** | Dummy node simplifies edge cases. Compare, attach smaller, advance. |
| **Template** | `dummy→compare→attach smaller→advance; attach remainder` |
| **TC / SC** | O(n+m) / O(1) |
| **Gotcha** | Don't forget to attach the remaining list at the end. |
| **One-liner** | *"Dummy start, always pick smaller head."* |

---

### Card #51: Merge K Sorted Lists

| | |
|---|---|
| **Pattern** | Min-Heap of K Heads |
| **Key Insight** | Heap always gives smallest among k lists. Pop → attach → push its next. |
| **Template** | `heap all heads; while heap: poll smallest, attach, push smallest.next` |
| **TC / SC** | O(N log k) / O(k) |
| **Gotcha** | Skip null nodes when adding to heap initially. |
| **One-liner** | *"Heap picks the global minimum, push next from that list."* |

---

### Card #52: Remove Nth from End

| | |
|---|---|
| **Pattern** | Two-Pointer Gap |
| **Key Insight** | Fast goes n ahead. Then both move. When fast reaches end, slow is at target. |
| **Template** | `fast n ahead; both move till fast.next==null; slow.next=slow.next.next` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Use dummy node (handles removing head). Gap = n. |
| **One-liner** | *"Create n-gap, walk together, slow lands one before target."* |

---

### Card #53: Reorder List

| | |
|---|---|
| **Pattern** | Find Middle + Reverse + Merge |
| **Key Insight** | 3 steps: (1) Find middle. (2) Reverse second half. (3) Interleave. |
| **Template** | `slow/fast→mid; reverse(mid.next); interleave first&second` |
| **TC / SC** | O(n) / O(1) |
| **Gotcha** | Cut the list (`slow.next=null`) before interleaving. |
| **One-liner** | *"Split at middle, reverse back half, zipper-merge."* |

---

## 🏷️ Matrix

---

### Card #54: Set Matrix Zeroes

| | |
|---|---|
| **Pattern** | First Row/Col as Markers |
| **Key Insight** | Use first row & col as in-place markers. Handle them last with boolean flags. |
| **Template** | `mark first row/col; fill inner; handle first row/col last` |
| **TC / SC** | O(m×n) / O(1) |
| **Gotcha** | Process inner cells first (skip row/col 0). Handle first row/col LAST. |
| **One-liner** | *"First row/col = markers. Process inside-out."* |

---

### Card #55: Spiral Matrix

| | |
|---|---|
| **Pattern** | Four Boundaries Shrink |
| **Key Insight** | top/bottom/left/right boundaries. Traverse edge → shrink → repeat. |
| **Template** | `right along top→top++; down along right→right--; left along bottom→bottom--; up along left→left++` |
| **TC / SC** | O(m×n) / O(1) |
| **Gotcha** | Check `top≤bottom` before bottom traversal, `left≤right` before left-column traversal. |
| **One-liner** | *"Four boundaries, four directions, shrink after each."* |

---

### Card #56: Rotate Image 90°

| | |
|---|---|
| **Pattern** | Transpose + Reverse Rows |
| **Key Insight** | Transpose (swap rows↔cols) then reverse each row = 90° clockwise. |
| **Template** | `swap(m[i][j], m[j][i]) for j>i; reverse each row` |
| **TC / SC** | O(n²) / O(1) |
| **Gotcha** | Transpose: j starts from `i+1` (avoid double swap). |
| **One-liner** | *"Transpose + reverse rows = clockwise 90°."* |

---

### Card #57: Word Search

| | |
|---|---|
| **Pattern** | DFS Backtracking on Grid |
| **Key Insight** | DFS from each cell matching first char. Mark '#' to avoid revisit. Restore on backtrack. |
| **Template** | `if match: mark '#', dfs 4 dirs, restore char; return if index==word.length` |
| **TC / SC** | O(m×n×4^L) / O(L) |
| **Gotcha** | Mark BEFORE recursing. Restore AFTER all directions tried. |
| **One-liner** | *"DFS every starting cell, mark visited, backtrack."* |

---

## 🏷️ Strings

---

### Card #58: Valid Parentheses

| | |
|---|---|
| **Pattern** | Stack Matching |
| **Key Insight** | Push opening. Pop for closing and verify match. End: stack empty = valid. |
| **Template** | `open→push; close→pop+check match; end: stack.isEmpty()` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Check stack not empty before popping. |
| **One-liner** | *"Push open, pop close, verify match, end empty."* |

---

### Card #59: Longest Palindromic Substring

| | |
|---|---|
| **Pattern** | Expand Around Center |
| **Key Insight** | Try every index as center (odd + even). Expand while chars match. Track longest. |
| **Template** | `for each i: expand(i,i) + expand(i,i+1); track max length+start` |
| **TC / SC** | O(n²) / O(1) |
| **Gotcha** | Two expansions per center: odd (i,i) and even (i,i+1). |
| **One-liner** | *"Every center, expand outward, track longest."* |

---

### Card #60: Palindromic Substrings (Count)

| | |
|---|---|
| **Pattern** | Expand Around Center (Count) |
| **Key Insight** | Same as above but count++ for every valid expansion. |
| **Template** | `expand: while match { count++; l--; r++ }` |
| **TC / SC** | O(n²) / O(1) |
| **Gotcha** | Every single character is a palindrome (counted in odd expansion). |
| **One-liner** | *"Same expand, but count each expansion instead of tracking max."* |

---

## 🏷️ Trees

---

### Card #61: Maximum Depth

| | |
|---|---|
| **Pattern** | Simple DFS Recursion |
| **Key Insight** | `depth = 1 + max(left, right)`. Null = 0. |
| **Template** | `if null: 0; return 1 + max(dfs(left), dfs(right))` |
| **TC / SC** | O(n) / O(h) |
| **One-liner** | *"1 + max of children. Null = 0."* |

---

### Card #62: Same Tree

| | |
|---|---|
| **Pattern** | Parallel DFS |
| **Key Insight** | Both null = true. One null or vals differ = false. Recurse both sides. |
| **Template** | `both null→T; one null/val diff→F; recurse left&&right` |
| **TC / SC** | O(n) / O(h) |
| **One-liner** | *"Null-null=true, mismatch=false, recurse both."* |

---

### Card #63: Invert Binary Tree

| | |
|---|---|
| **Pattern** | Swap + Recurse |
| **Key Insight** | Swap left and right children. Recurse on both. |
| **Template** | `swap(left, right); invert(left); invert(right)` |
| **TC / SC** | O(n) / O(h) |
| **One-liner** | *"Swap children at every node."* |

---

### Card #64: Binary Tree Maximum Path Sum

| | |
|---|---|
| **Pattern** | DFS with Global Max |
| **Key Insight** | At each node: full path = left + root + right (update global). Return single branch (for parent). |
| **Template** | `left=max(0,dfs(l)); right=max(0,dfs(r)); global=max(global, l+root+r); return root+max(l,r)` |
| **TC / SC** | O(n) / O(h) |
| **Gotcha** | Clamp negative branches to 0 (don't take them). Return SINGLE path to parent. |
| **One-liner** | *"Update global with full path. Return one-branch contribution."* |

---

### Card #65: Level Order Traversal

| | |
|---|---|
| **Pattern** | BFS with Size-Based Levels |
| **Key Insight** | Queue BFS. Process `queue.size()` nodes per level. |
| **Template** | `while queue: size=queue.size(); for size times: poll, add children` |
| **TC / SC** | O(n) / O(n) |
| **One-liner** | *"BFS, group by level using queue size."* |

---

### Card #66: Serialize/Deserialize Binary Tree

| | |
|---|---|
| **Pattern** | Preorder DFS with "null" markers |
| **Key Insight** | Serialize: preorder, nulls marked. Deserialize: consume tokens in same order. |
| **Template** | `serialize: val+","+dfs(l)+dfs(r); deserialize: poll from queue, recurse` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Use "null" string as sentinel. Split by comma for queue. |
| **One-liner** | *"Preorder + null markers. Deserialize by consuming tokens."* |

---

### Card #67: Subtree of Another Tree

| | |
|---|---|
| **Pattern** | DFS + Same Tree Check |
| **Key Insight** | At each node, check if it's the same tree as subRoot. Otherwise recurse. |
| **Template** | `if isSameTree(root, sub): true; else isSubtree(left) \|\| isSubtree(right)` |
| **TC / SC** | O(m×n) / O(h) |
| **One-liner** | *"At every node, try isSameTree."* |

---

### Card #68: Construct from Preorder + Inorder

| | |
|---|---|
| **Pattern** | Preorder Root + Inorder Split |
| **Key Insight** | Preorder's next = root. Inorder position splits left/right subtrees. |
| **Template** | `root=preorder[idx++]; split inorder at root; recurse left, right` |
| **TC / SC** | O(n) / O(n) |
| **Gotcha** | Use HashMap for O(1) inorder index lookup. Global preorder index. |
| **One-liner** | *"Preorder gives root, inorder gives partition."* |

---

### Card #69: Validate BST

| | |
|---|---|
| **Pattern** | Range Validation DFS |
| **Key Insight** | Pass valid range [min, max]. Node must be within range. Narrow for children. |
| **Template** | `isValid(node, min, max): node.val must be in (min,max); left→[min,val]; right→[val,max]` |
| **TC / SC** | O(n) / O(h) |
| **Gotcha** | Use `long` for boundaries (node vals can be Integer.MIN/MAX). Strictly less/greater. |
| **One-liner** | *"Each node constrained by ancestor-imposed range."* |

---

### Card #70: Kth Smallest in BST

| | |
|---|---|
| **Pattern** | Inorder Traversal + Count |
| **Key Insight** | Inorder of BST = sorted. Count to k during traversal. |
| **Template** | `dfs(left); count++; if count==k: result=val; dfs(right)` |
| **TC / SC** | O(H+k) / O(h) |
| **One-liner** | *"Inorder = sorted. Stop at kth."* |

---

### Card #71: LCA of BST

| | |
|---|---|
| **Pattern** | BST Split Point |
| **Key Insight** | Both left → go left. Both right → go right. Split → current is LCA. |
| **Template** | `while: both>root→right; both<root→left; else return root` |
| **TC / SC** | O(h) / O(1) |
| **Gotcha** | Works only for BST (exploits ordering). Iterative = O(1) space. |
| **One-liner** | *"Where the two nodes split = LCA."* |

---

## 🏷️ Tries

---

### Card #72: Implement Trie

| | |
|---|---|
| **Pattern** | 26-Children Node Tree |
| **Key Insight** | Each node: 26 children + isEnd flag. Insert: create path. Search: follow path + check end. |
| **Template** | `insert: create missing nodes; search: follow path, check isEnd; startsWith: follow path, check exists` |
| **TC / SC** | O(L) per op / O(N×26) |
| **One-liner** | *"Character tree: follow/create paths, mark ends."* |

---

### Card #73: Add and Search Words ('.' wildcard)

| | |
|---|---|
| **Pattern** | Trie + DFS on '.' |
| **Key Insight** | Normal Trie search, but on '.', try ALL 26 children recursively. |
| **Template** | `if '.': for all children: if dfs matches → true; else normal trie follow` |
| **TC / SC** | O(26^L) worst / O(N×26) |
| **Gotcha** | '.' can match any existing child — must try all non-null children. |
| **One-liner** | *"Trie search + wildcard branches to all children."* |

---

### Card #74: Word Search II

| | |
|---|---|
| **Pattern** | Trie + Board DFS |
| **Key Insight** | Build Trie from words. DFS board guided by Trie (prunes invalid paths). Store word at leaf. |
| **Template** | `buildTrie(words); for each cell: dfs following trie; if trie.word≠null: add result` |
| **TC / SC** | O(m×n×4^L) / O(W×L) |
| **Gotcha** | Set `root.word=null` after finding (avoid duplicates). Mark board '#' during DFS. |
| **One-liner** | *"Trie prunes board DFS — only explore valid prefixes."* |

---

## 🏷️ Heap / Priority Queue

---

### Card #75: Find Median from Data Stream

| | |
|---|---|
| **Pattern** | Two Heaps (Max + Min) |
| **Key Insight** | Left max-heap (smaller half) + Right min-heap (larger half). Median from tops. |
| **Template** | `add to left; move left.max to right; if left.size<right.size: move back` |
| **TC / SC** | O(log n) add / O(1) median / O(n) space |
| **Gotcha** | Left can have at most 1 more element. Always add to left first, then balance. |
| **One-liner** | *"Max-heap small half, min-heap large half, median at boundary."* |

---

## 🧠 Master Cheat Card — Pattern Recognition

```
┌──────────────────────────────────────────────────────────────────┐
│                    INSTANT PATTERN TRIGGERS                        │
├──────────────────────────────────────────────────────────────────┤
│                                                                   │
│  "Find pair/complement"         → HashMap                         │
│  "Sorted + pair"                → Two Pointers                    │
│  "Subarray/substring + window"  → Sliding Window                  │
│  "Sorted + find"                → Binary Search                   │
│  "Min/max subarray product"     → Prefix-Suffix                   │
│  "How many ways / min cost"     → DP                              │
│  "Connected / reachable"        → DFS/BFS                         │
│  "Order / dependencies"         → Topological Sort                │
│  "Overlapping ranges"           → Sort + Merge                    │
│  "Linked list middle"           → Slow/Fast                       │
│  "In-place matrix"              → Use first row/col               │
│  "Bracket matching"             → Stack                           │
│  "Palindrome"                   → Expand from center              │
│  "Tree path/depth"              → DFS recursion                   │
│  "Prefix lookup"                → Trie                            │
│  "Top-K / streaming"            → Heap                            │
│  "No + or - operator"           → Bit manipulation                │
│  "Cycle in list"                → Floyd's two pointers            │
│                                                                   │
└──────────────────────────────────────────────────────────────────┘
```

---

## ⚡ Quick Complexity Reference

| Problem | Time | Space |
|---------|------|-------|
| Two Sum | O(n) | O(n) |
| 3Sum | O(n²) | O(1) |
| Max Subarray | O(n) | O(1) |
| Coin Change | O(a×c) | O(a) |
| LIS | O(n²) | O(n) |
| LCS | O(m×n) | O(m×n) |
| Course Schedule | O(V+E) | O(V+E) |
| Merge Intervals | O(n log n) | O(n) |
| Merge K Lists | O(N log k) | O(k) |
| Word Search | O(mn×4^L) | O(L) |
| Min Window Substr | O(n) | O(1) |
| Find Median Stream | O(log n) | O(n) |
| Binary Search | O(log n) | O(1) |
| Trie Operations | O(L) | O(N×26) |

---

## 🎯 30-Second Recall Drill

| # | Problem | One-Phrase Solution |
|---|---------|-------------------|
| 1 | Two Sum | HashMap complement |
| 2 | Stock | Track min, maximize diff |
| 3 | Duplicate | Set.add returns false |
| 4 | Product | Prefix × Suffix |
| 5 | Max Subarray | Kadane: extend or restart |
| 6 | Max Product | Prefix+Suffix both directions |
| 7 | Consecutive | Set, start from sequence head |
| 8 | 3Sum | Sort + fix + two pointers |
| 9 | Container | Move shorter wall inward |
| 10 | No-Repeat Substr | Window + set shrink on dup |
| 11 | Char Replace | Window - maxFreq ≤ k |
| 12 | Min Window | Expand satisfy, shrink minimize |
| 13 | Rotated Min | Mid vs right comparison |
| 14 | Rotated Search | Find sorted half, check target |
| 15 | Climb Stairs | Fibonacci |
| 16 | Coin Change | dp[amt] = min(1+dp[amt-coin]) |
| 17 | LIS | dp[i] = max(dp[j]+1) if nums[j]<nums[i] |
| 18 | LCS | Match=diag+1, else max(top,left) |
| 19 | Word Break | dp[j] valid + s[j..i] is word |
| 20 | House Robber | max(prev2+curr, prev1) |
| 21 | Course Sched | Kahn's topo sort, check count |
| 22 | Islands | DFS sink from each '1' |
| 23 | Merge Intervals | Sort start, extend end |
| 24 | Meeting Rooms II | Sweep line: starts/ends |
| 25 | Reverse List | Save-flip-advance, return prev |
| 26 | Merge K | Min-heap of heads |
| 27 | Rotate Image | Transpose + reverse rows |
| 28 | Valid Parens | Stack push/pop match |
| 29 | Max Path Sum | Return one branch, update global with both |
| 30 | Validate BST | Range [min,max] narrows down |
| 31 | Trie | 26-children nodes + isEnd |
| 32 | Find Median | Two heaps balanced |

---

## 📝 Usage Tips

1. **Before interview**: Skim the 30-Second Recall Drill table (2 min)
2. **Pattern stuck?**: Check the Master Cheat Card for trigger words
3. **Complexity check**: Glance at Quick Complexity Reference
4. **Deep dive needed**: Go to specific card number for template + gotchas

---

> **File**: `blind75-flashcards.md`
> **Last Updated**: June 2026
> **Total Cards**: 75 problems across 14 patterns
