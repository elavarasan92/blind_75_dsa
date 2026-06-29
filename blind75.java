https://leetcode.com/problems/two-sum/
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                return new int[] { map.get(target - nums[i]), i };
            } else {
                map.put(nums[i], i);
            }
        }
        return new int[0];
    }
}

https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
class Solution {
    public int maxProfit(int[] prices) {
        int minSoFar = prices[0];
        int max = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > minSoFar) {
                max = Math.max(max, prices[i] - minSoFar);
            } else {
                minSoFar = prices[i];
            }
        }
        return max;
    }
}

https://leetcode.com/problems/contains-duplicate/description/
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num))
                return true;
        }
        return false;
    }
}

https://leetcode.com/problems/product-of-array-except-self/description/
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        Arrays.fill(prefix, 1);
        Arrays.fill(suffix, 1);
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = prefix[i] * suffix[i];
        }
        return res;
    }
}

https://leetcode.com/problems/maximum-subarray/description/
class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int currSum = 0, maxSum = Integer.MIN_VALUE;
        for (int num : nums) {
            currSum = Math.max(currSum + num, num);
            maxSum = Math.max(maxSum, currSum);
        }
        return maxSum;
    }
}

https://leetcode.com/problems/maximum-product-subarray/description/
class Solution {
    public int maxProduct(int[] nums) {
        int prefix = 1;
        int suffix = 1;
        int maxProduct = Integer.MIN_VALUE;
        int n = nums.length;
        for (int i = 0; i < nums.length; i++) {
            if (prefix == 0)
                prefix = 1;
            if (suffix == 0)
                suffix = 1;
            prefix *= nums[i];
            suffix *= nums[n - 1 - i];
            maxProduct = Math.max(maxProduct, Math.max(prefix, suffix));
        }
        return maxProduct;
    }
}

https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/
class Solution {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[right]) {
                right = mid;
            } else {
                left = mid+1;
            }
        }
        return nums[left];
    }
}

https://leetcode.com/problems/search-in-rotated-sorted-array/description/
class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}

https://leetcode.com/problems/3sum/description/
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            int l = i + 1;
            int r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(List.of(nums[i], nums[l], nums[r]));
                    while (l < r && nums[l] == nums[l + 1])
                        l++;
                    while (l < r && nums[r] == nums[r - 1])
                        r--;
                    l++;
                    r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return res;
    }
}

https://leetcode.com/problems/container-with-most-water/description/
class Solution {
    public int maxArea(int[] height) {
        int l = 0;
        int r = height.length-1;
        int maxArea = 0;
        while (l < r) {
            int breadth = Math.min(height[l], height[r]);
            int length = r - l;
            int area = length * breadth;
            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}

https://leetcode.com/problems/sum-of-two-integers/description/
class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }
}

https://leetcode.com/problems/number-of-1-bits/description/
class Solution {
    public int hammingWeight(int n) {
        int count =0;
        while(n !=0){
            int lastbit = n&1;
            if(lastbit ==1) count++;
            n = n >> 1;
        }
        return count;
    }
}

https://leetcode.com/problems/counting-bits/description/
class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            res[i] = res[i >> 1] + (i & 1);
        }
        return res;
    }
}

https://leetcode.com/problems/missing-number/description/
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = (n * (n + 1)) / 2;
        int curr = 0;
        for (int num : nums) {
            curr += num;
        }
        return sum - curr;
    }
}

https://leetcode.com/problems/reverse-bits/description/
class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res <<= 1;
            res = res | (n & 1);
            n >>= 1;
        }
        return res;
    }
}

https://leetcode.com/problems/climbing-stairs/description/
class Solution {
    public int climbStairs(int n) {
        if (n <= 1)
            return 1;
        int prev2 = 1;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int curr = prev2 + prev1;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

https://leetcode.com/problems/coin-change/description/
class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int amt = 1; amt <= amount; amt++) {
            for (int coin : coins) {
                if (coin <= amt) {
                    dp[amt] = Math.min(dp[amt], 1 + dp[amt - coin]);
                }
            }
        }
        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}

https://leetcode.com/problems/longest-increasing-subsequence/description/
class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int max = 1;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
            }
            max = Math.max(max, dp[i]);
        }
        return max;
    }
}

https://leetcode.com/problems/longest-common-subsequence/description/
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m+1][n+1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
}

https://leetcode.com/problems/word-break/description/
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 0; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordDict.contains(s.substring(j, i))) {
                    dp[i] = true;
                }
            }
        }
        return dp[s.length()];
    }
}

https://leetcode.com/problems/combination-sum-iv/description/
class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int i = 1; i <= target; i++) {
            for (int num : nums) {
                if (num <= i) {
                    dp[i] += dp[i - num];
                }
            }
        }
        return dp[target];
    }
}

https://leetcode.com/problems/house-robber/description/
class Solution {
    public int rob(int[] nums) {
        int prev2 = 0;
        int prev1 = 0;
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            int curr = Math.max(prev2 + nums[i], prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

https://leetcode.com/problems/house-robber-ii/description/
class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        return Math.max(robHouse(nums, 0, n - 2), robHouse(nums, 1, n - 1));
    }

    public int robHouse(int[] nums, int start, int end) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = start; i <= end; i++) {
            int curr = Math.max(prev2 + nums[i], prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

https://leetcode.com/problems/decode-ways/description/
class Solution {
    public int numDecodings(String s) {
        int[] dp = new int[s.length() + 1];
        dp[0] = 1;
        dp[1] = s.charAt(0) == '0' ? 0 : 1;
        for(int i=2;i<=s.length();i++){
            int oneDigit = Integer.parseInt(s.substring(i-1,i));
            int twoDigit = Integer.parseInt(s.substring(i-2,i));

            if(oneDigit >=1){
                dp[i] += dp[i-1];
            }

            if(twoDigit >=10 && twoDigit <=26){
                dp[i] += dp[i-2];
            }
        }
        return dp[s.length()];
    }
}

https://leetcode.com/problems/unique-paths/description/
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}

https://leetcode.com/problems/jump-game/description/
class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach)
                return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }
}

https://leetcode.com/problems/clone-graph/description/
/*
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
}
*/

class Solution {
    Map<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null)
            return null;
        if (map.containsKey(node)) {
            return map.get(node);
        }
        Node clone = new Node(node.val);
        map.put(node, clone);
        if (node.neighbors != null) {
            for (Node neighbor : node.neighbors) {
                clone.neighbors.add(cloneGraph(neighbor));
            }
        }

        return clone;
    }
}

https://leetcode.com/problems/course-schedule/description/
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];
            graph.get(prereq).add(course);
            indegree[course]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0)
                queue.add(i);
        }

        int count = 0;
        while (!queue.isEmpty()) {
            int polled = queue.poll();
            count++;
            for (int neighbour : graph.get(polled)) {
                indegree[neighbour]--;
                if (indegree[neighbour] == 0) {
                    queue.add(neighbour);
                }
            }
        }
        return count == numCourses;
    }
}

https://leetcode.com/problems/pacific-atlantic-water-flow/description/
class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int row = heights.length;
        int col = heights[0].length;
        List<List<Integer>> res = new ArrayList<>();
        boolean[][] pacific = new boolean[row][col];
        boolean[][] atlantic = new boolean[row][col];

        for (int i = 0; i < col; i++) {
            dfs(heights, 0, i, Integer.MIN_VALUE, pacific);
            dfs(heights, row - 1, i, Integer.MIN_VALUE, atlantic);
        }

        for (int i = 0; i < row; i++) {
            dfs(heights, i, 0, Integer.MIN_VALUE, pacific);
            dfs(heights, i, col - 1, Integer.MIN_VALUE, atlantic);
        }

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    res.add(List.of(i, j));
                }
            }
        }
        return res;
    }

    public void dfs(int[][] heights, int r, int c, int prevHeight, boolean[][] visited) {
        if (r < 0 || r >= heights.length || c < 0 || c >= heights[0].length || heights[r][c] < prevHeight
                || visited[r][c]) {
            return;
        }
        visited[r][c] = true;
        dfs(heights, r + 1, c, heights[r][c], visited);
        dfs(heights, r, c + 1, heights[r][c], visited);
        dfs(heights, r - 1, c, heights[r][c], visited);
        dfs(heights, r, c - 1, heights[r][c], visited);
    }
}

https://leetcode.com/problems/number-of-islands/description/
class Solution {
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int count = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == '0') {
            return;
        }
        grid[r][c] = '0';
        dfs(grid, r + 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r - 1, c);
        dfs(grid, r, c - 1);
    }
}

https://leetcode.com/problems/longest-consecutive-sequence/
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int max = 0;
        for (int num : set) {
            int count = 1;
            if (!set.contains(num - 1)) {
                while (set.contains(num + 1)) {
                    count++;
                    num++;
                }
            }
            max = Math.max(max, count);
        }
        return max;
    }
}

https://neetcode.io/problems/foreign-dictionary
class Solution {
    public String foreignDictionary(String[] words) {
        // Create adjacency list to represent the graph
        List<List<Integer>> graph = new ArrayList<>();

        // Track in-degree (number of incoming edges) for each character
        int[] indegree = new int[26]; // 26 letters in the alphabet
        // Track which characters are actually seen in the input
        boolean[] seen = new boolean[26];

        // Counter to keep track of total distinct characters
        int totalCharCount = 0;

        // Initialize graph with 26 empty lists (one for each character)
        for (int i = 0; i < 26; i++) {
            graph.add(new ArrayList<>());
        }

        // Mark all characters that appear in the words
        for (String str : words) {
            for (char ch : str.toCharArray()) {
                seen[ch - 'a'] = true;
            }
        }

        // Count how many distinct characters are seen
        for (boolean b : seen) {
            if (b == true) {
                totalCharCount++;
            }
        }

        // Build the graph by comparing adjacent words
        for (int i = 0; i < words.length - 1; i++) {
            String s1 = words[i];
            String s2 = words[i + 1];
            int s1Len = s1.length();
            int s2Len = s2.length();
            int len = Math.min(s1Len, s2Len);

            // Edge case: If s1 is longer than s2 and s1 starts with s2, invalid order
            if (s1Len > s2Len && s1.startsWith(s2)) {
                return ""; // Invalid lexicographical order
            }

            // Compare characters of the two words
            for (int j = 0; j < len; j++) {
                int u = s1.charAt(j) - 'a'; // Index of character in s1
                int v = s2.charAt(j) - 'a'; // Index of character in s2
                if (u != v) {
                    // Add edge u -> v (u comes before v)
                    graph.get(u).add(v);
                    indegree[v]++; // Increment in-degree of v
                    break; // Only the first different character matters
                }
            }
        }

        // Initialize queue for topological sort
        Queue<Integer> queue = new LinkedList<>();

        // Add all characters with 0 in-degree (i.e., no dependencies)
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0 && seen[i]) {
                queue.add(i);
            }
        }

        // Perform topological sort using BFS
        StringBuilder result = new StringBuilder();
        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.append((char) (current + 'a')); // Convert index back to character
            // Reduce in-degree of all neighbors and add to queue if in-degree becomes 0
            for (int v : graph.get(current)) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }

        // If not all characters are included, cycle must exist or incomplete order
        if (totalCharCount != result.length()) {
            return "";
        }

        System.out.println("Result : " + result.toString());
        return result.toString();
    }
}

https://neetcode.io/problems/valid-tree
class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u); // since undirected graph
        }

        boolean noCycles = dfs(0, -1, graph, visited);

        return noCycles && n == visited.size();

    }

    public boolean dfs(int curNode, int prevNode, List<List<Integer>> graph, Set<Integer> visited) {
        if (visited.contains(curNode)) {
            return false;
        }

        visited.add(curNode);

        for (int neighbourNode : graph.get(curNode)) {
            if (neighbourNode == prevNode) {
                continue;
            }
            if (dfs(neighbourNode, curNode, graph, visited) == false) {
                return false;
            }
        }
        return true;
    }
}

https://neetcode.io/problems/count-connected-components
class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            // since this is undirected
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int result = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, graph, visited);
                result++;
            }
        }
        return result;
    }

    public void dfs(int node, List<List<Integer>> graph, boolean[] visited) {
        visited[node] = true;
        for (int neighbour : graph.get(node)) {
            if (!visited[neighbour]) {
                dfs(neighbour, graph, visited);
            }
        }
    }
}

https://leetcode.com/problems/insert-interval/description/
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int n = intervals.length;
        int i = 0;
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }
        result.add(newInterval);
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }
        return result.toArray(new int[0][0]);
    }
}

https://leetcode.com/problems/insert-interval/
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int n = intervals.length;
        int i = 0;
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }
        result.add(newInterval);
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }
        return result.toArray(new int[0][0]);
    }
}

https://leetcode.com/problems/merge-intervals/description/
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> (a[0] - b[0]));
        List<int[]> res = new ArrayList<>();
        int[] currInterval = intervals[0];
        res.add(currInterval);
        for (int[] nextInterval : intervals) {
            if (currInterval[1] >= nextInterval[0]) {
                currInterval[1] = Math.max(currInterval[1], nextInterval[1]);
            } else {
                currInterval = nextInterval;
                res.add(currInterval);
            }
        }
        return res.toArray(new int[0][]);
    }
}

https://leetcode.com/problems/non-overlapping-intervals/description/
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int prevEnd = intervals[0][1];
        int n = intervals.length;
        int count = 0;
        for (int i = 1; i < n; i++) {
            if (prevEnd <= intervals[i][0]) {
                count++;
                prevEnd = intervals[i][1];
            }
        }
        return n - count;
    }
}

https://www.geeksforgeeks.org/problems/attend-all-meetings/1
class Solution {
    static boolean canAttend(int[][] arr) {
        // Sort the intervals by their start times
        // Comparator: compare based on the first element of each interval
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        // Keep track of the previous interval to compare overlaps
        int[] prevInterval = arr[0];

        // Iterate through the intervals starting from the second one
        for (int i = 1; i < arr.length; i++) {
            // If the end time of the previous interval is greater than
            // the start time of the current one, there's an overlap
            if (prevInterval[1] > arr[i][0]) {
                return false; // Overlapping intervals → cannot attend all
            } else {
                // Update prevInterval to the current one (no conflict)
                prevInterval = arr[i];
            }
        }

        // If no overlaps found, return true (can attend all intervals)
        return true;
    }
}

https://www.interviewbit.com/problems/meeting-rooms/
public class Solution {
    public int solve(int[][] A) {
        int[][] intervals = A;
        int n = intervals.length;
        int[] start = new int[n];
        int[] end = new int[n];

        for(int i=0;i<n;i++){
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int s=0,e=0,count=0,res=0;

        while(s<n){
            if(start[s] < end[e]){
                s++;
                count++;
            }else{
                e++;
                count--;
            }
            res = Math.max(res,count);
        }
        return res;
    }
}

https://leetcode.com/problems/reverse-linked-list/description/
/**
 * public class ListNode {
 *     int val;
 *     ListNode next;
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        while(head != null){
            ListNode headNext = head.next;
            head.next = prev;
            prev = head;
            head = headNext;
        }
        return prev;
    }
}

https://leetcode.com/problems/linked-list-cycle/description/
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast)
                return true;
        }
        return false;
    }
}

https://leetcode.com/problems/merge-two-sorted-lists/description/
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                curr.next = list1;
                list1= list1.next;
            }else{
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        if(list1 != null){
            curr.next = list1;
        }
        if(list2 != null){
            curr.next = list2;
        }
        return dummy.next;
    }
}

https://leetcode.com/problems/merge-k-sorted-lists/description/
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        Queue<ListNode> minheap = new PriorityQueue<>((a, b) -> (a.val - b.val));
        for (ListNode node : lists) {
            if (node != null)
                minheap.add(node);
        }
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while (!minheap.isEmpty()) {
            ListNode smallest = minheap.poll();
            curr.next = smallest;
            curr = curr.next;
            if (smallest.next != null) {
                minheap.add(smallest.next);
            }
        }
        return dummy.next;
    }
}


https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = dummy;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}

https://leetcode.com/problems/reorder-list/description/
class Solution {
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = reverse(slow.next);
        slow.next = null;

        ListNode first = head;

        while (first != null && second != null) {
            ListNode firstNext = first.next;
            ListNode secondNext = second.next;

            first.next = second;
            second.next = firstNext;

            first = firstNext;
            second = secondNext;
        }
    }

    public ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode tempNext = node.next;
            node.next = prev;
            prev = node;
            node = tempNext;
        }
        return prev;
    }
}


https://leetcode.com/problems/set-matrix-zeroes/description/
class Solution {
    public void setZeroes(int[][] matrix) {
        boolean firstRowZero = false;
        boolean firstColZero = false;
        int r = matrix.length;
        int c = matrix[0].length;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (matrix[i][j] == 0) {
                    if (i == 0)
                        firstRowZero = true;
                    if (j == 0)
                        firstColZero = true;
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }

        for (int i = 1; i < r; i++) {
            for (int j = 1; j < c; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (firstRowZero) {
            for (int i = 0; i < c; i++) {
                matrix[0][i] = 0;
            }
        }

        if (firstColZero) {
            for (int i = 0; i < r; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}

https://leetcode.com/problems/spiral-matrix/description/
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
            }
            bottom--;
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
            }
            left++;
        }
        return result;
    }
}

https://leetcode.com/problems/rotate-image/description/
class Solution {
    public void rotate(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n/2;j++){
                int temp= matrix[i][j];
                matrix[i][j]= matrix[i][n-1-j];
                matrix[i][n-1-j]= temp;
            }
        }

    }
}

https://leetcode.com/problems/word-search/description/
class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0) && dfs(board, i, j, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(char[][] board, int r, int c, String word, int index) {
        if (index == word.length())
            return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(index))
            return false;

        char ch = board[r][c];
        board[r][c] = '#';
        boolean found = dfs(board, r + 1, c, word, index + 1) || dfs(board, r, c + 1, word, index + 1)
                || dfs(board, r - 1, c, word, index + 1) || dfs(board, r, c - 1, word, index + 1);
        board[r][c] = ch;
        return found;
    }
}

https://leetcode.com/problems/longest-substring-without-repeating-characters/description/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int l = 0;
        int max = 0;
        for (int r = 0; r < s.length(); r++) {
            while (set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            max = Math.max(max, r - l + 1);
        }
        return max;
    }
}

https://leetcode.com/problems/longest-repeating-character-replacement/description/

class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);
            if ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}

https://leetcode.com/problems/minimum-window-substring/description/

class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length())
            return "";
        int[] tFreq = new int[128];
        for (char ch : t.toCharArray()) {
            tFreq[ch]++;
        }
        int l = 0, r = 0, required = t.length(), minLen = Integer.MAX_VALUE, start = 0;
        while (r < s.length()) {
            if (tFreq[s.charAt(r)] > 0) {
                required--;
            }
            tFreq[s.charAt(r)]--;
            while (required == 0) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }
                tFreq[s.charAt(l)]++;
                if (tFreq[s.charAt(l)] > 0) {
                    required++;
                }
                l++;
            }
            r++;
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}

https://leetcode.com/problems/valid-anagram/
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int fr : freq) {
            if (fr > 0)
                return false;
        }
        return true;
    }
}

https://leetcode.com/problems/group-anagrams/description/
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chArr = str.toCharArray();
            Arrays.sort(chArr);
            String sorted = new String(chArr);
            if (map.containsKey(sorted)) {
                map.get(sorted).add(str);
            } else {
                map.put(sorted, new ArrayList<>());
                map.get(sorted).add(str);
            }
        }
        return new ArrayList<>(map.values();
    }
}

https://leetcode.com/problems/valid-parentheses/
class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty())
                    return false;
                char poped = stack.pop();
                if (!(poped == '(' && ch == ')' || poped == '{' && ch == '}' || poped == '[' && ch == ']')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

https://leetcode.com/problems/valid-palindrome/
class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) {
                l++;
            }
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) {
                r--;
            }
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}

https://leetcode.com/problems/longest-palindromic-substring/
class Solution {
    int len = 0, start = 0;
    public String longestPalindrome(String s) {
        for (int i = 0; i < s.length(); i++) {
            expandAroundCenter(s, i, i);
            expandAroundCenter(s, i, i + 1);
        }
        return s.substring(start, start + len);
    }
    public void expandAroundCenter(String s, int l, int r) {
        while (l >= 0 && r <= s.length() - 1 && s.charAt(l) == s.charAt(r)) {
            if (r - l + 1 > len) {
                len = r - l + 1;
                start = l;
            }
            l--;
            r++;
        }
    }
}

https://leetcode.com/problems/palindromic-substrings/
class Solution {
    int count = 0;
    public int countSubstrings(String s) {
        for (int i = 0; i < s.length(); i++) {
            expandAroundCenter(s, i, i);
            expandAroundCenter(s, i, i + 1);
        }
        return count;
    }
    public void expandAroundCenter(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
            count++;
        }
    }
}

https://neetcode.io/problems/string-encode-and-decode
public class Codec {
    // Encodes a list of strings to a single string.
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            // Append length of string
            sb.append(s.length());
            // Append separator
            sb.append('#');
            // Append actual string
            sb.append(s);
        }
        return sb.toString();
    }
    // Decodes a single string to a list of strings.
    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            // Find position of '#'
            int j = i;
            while (s.charAt(j) != '#') {
                j++;
            }
            // Length of next string
            int length = Integer.parseInt(s.substring(i, j));
            // Move pointer after '#'
            j++;
            // Extract the actual string
            String str = s.substring(j, j + length);
            result.add(str);
            // Move pointer to next encoded string
            i = j + length;
        }
        return result;
    }
}


https://leetcode.com/problems/maximum-depth-of-binary-tree/description/
/**
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 * }
 */
class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}


https://leetcode.com/problems/same-tree/description/
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null)
            return true;
        if (p == null || q == null || p.val != q.val)
            return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}

https://leetcode.com/problems/invert-binary-tree/description/
class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null)
            return null;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}

https://leetcode.com/problems/binary-tree-maximum-path-sum/description/
class Solution {
    int maxPathSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxPathSum;
    }
    public int dfs(TreeNode root) {
        if (root == null)
            return 0;
        int leftMax = Math.max(0, dfs(root.left));
        int rightMax = Math.max(0, dfs(root.right));
        maxPathSum = Math.max(maxPathSum, root.val + leftMax + rightMax);
        return root.val + Math.max(leftMax, rightMax);
    }
}

https://leetcode.com/problems/binary-tree-level-order-traversal/description/
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> graph = new ArrayList<>();
        if(root == null) return graph;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> curr = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode polled = queue.poll();
                curr.add(polled.val);
                if(polled.left != null) queue.add(polled.left);
                if(polled.right != null) queue.add(polled.right);
            }
            graph.add(curr);
        }
        return graph;
    }
}

https://leetcode.com/problems/serialize-and-deserialize-binary-tree/description/
public class Codec {
    StringBuilder sb = new StringBuilder();
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        dfs(root);
        return sb.toString();
    }
    public void dfs(TreeNode root) {
        if (root == null)
            sb.append("null,");
        else{
            sb.append(root.val).append(",");
            dfs(root.left);
            dfs(root.right);
        }
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));
        return dfs(queue);
    }
    public TreeNode dfs(Queue<String> queue) {
        String polled = queue.poll();
        if (polled.equals("null"))
            return null;
        TreeNode root = new TreeNode(Integer.parseInt(polled));
        root.left = dfs(queue);
        root.right = dfs(queue);
        return root;
    }
}

https://leetcode.com/problems/subtree-of-another-tree/description/
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null)
            return false;
        if (isSameTree(root, subRoot))
            return true;
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null)
            return true;
        if (p == null || q == null || p.val != q.val)
            return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}

https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/description/
class Solution {
    Map<Integer, Integer> inorderMap = new HashMap<>();
    int preorderIdx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return dfs(preorder, 0, inorder.length - 1);
    }
    public TreeNode dfs(int[] preorder, int left, int right) {
        if (left > right)
            return null;
        int val = preorder[preorderIdx++];
        TreeNode root = new TreeNode(val);
        root.left = dfs(preorder, left, inorderMap.get(val) - 1);
        root.right = dfs(preorder, inorderMap.get(val) + 1, right);
        return root;
    }
}

https://leetcode.com/problems/validate-binary-search-tree/description/
class Solution {
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValid(TreeNode root, long left, long right) {
        if (root == null)
            return true;
        if (root.val <= left || root.val >= right) {
            return false;
        }
        return isValid(root.left, left, root.val) && isValid(root.right, root.val, right);
    }
}

https://leetcode.com/problems/kth-smallest-element-in-a-bst/
class Solution {
    int result = -1;
    int count = 0;
    public int kthSmallest(TreeNode root, int k) {
        dfs(root, k);
        return result;
    }
    public void dfs(TreeNode root, int k) {
        if (root == null)
            return;
        dfs(root.left, k);
        count++;
        if (count == k) {
            result = root.val;
            return;
        }
        dfs(root.right, k);
    }
}

https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/description/
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else {
                return root;
            }
        }
        return null;
    }
}

https://leetcode.com/problems/implement-trie-prefix-tree/description/
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd = false;
}
class Trie {
    private TrieNode root = null;
    public Trie() {
        root = new TrieNode();
    }
    public void insert(String word) {
        TrieNode curr = root;
        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEnd = true;
    }
    public boolean search(String word) {
        TrieNode curr = searchPrefix(word);
        return curr != null && curr.isEnd;
    }
    public boolean startsWith(String prefix) {
        return searchPrefix(prefix) != null;
    }
    public TrieNode searchPrefix(String prefix) {
        TrieNode curr = root;
        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';
            if (curr.children[idx] == null)
                return null;
            curr = curr.children[idx];
        }
        return curr;
    }
}

https://leetcode.com/problems/design-add-and-search-words-data-structure/description/
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd = false;
}
class WordDictionary {
    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }
    public void addWord(String word) {
        TrieNode curr = root;
        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEnd = true;
    }
    public boolean search(String word) {
        TrieNode curr = root;
        return dfs(word, 0, curr);
    }
    public boolean dfs(String word, int index, TrieNode node) {
        if (index == word.length()) {
            return node.isEnd;
        }
        char ch = word.charAt(index);
        if (ch == '.') {
            for (int i = 0; i < 26; i++) {
                if (node.children[i] != null && dfs(word, index + 1, node.children[i])) {
                    return true;
                }
            }
        } else {
            int chIdx = ch - 'a';
            if (node.children[chIdx] == null) {
                return false;
            }
            return dfs(word, index + 1, node.children[chIdx]);
        }
        return false;
    }
}

https://leetcode.com/problems/word-search-ii/description/
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    String word = null;
}
class Solution {
    List<String> result = new ArrayList<>();
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = buildTrie(words);
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(root, board, i, j);
            }
        }
        return result;
    }
    public void dfs(TrieNode root, char[][] board, int i, int j) {
        if (i < 0 || j < 0 || i > board.length - 1 || j > board[0].length - 1) {
            return;
        }
        char ch = board[i][j];
        int idx = ch - 'a';
        if (ch == '#' || root.children[idx] == null) {
            return;
        }
        root = root.children[idx];
        if (root.word != null) {
            result.add(root.word);
            root.word = null;
        }
        board[i][j] = '#';
        dfs(root, board, i + 1, j);
        dfs(root, board, i - 1, j);
        dfs(root, board, i, j - 1);
        dfs(root, board, i, j + 1);
        board[i][j] = ch;

    }
    public TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode curr = root;
            for (char ch : word.toCharArray()) {
                int idx = ch - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.word = word;
        }
        return root;
    }
}

https://leetcode.com/problems/merge-k-sorted-lists/description/
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        Queue<ListNode> minheap = new PriorityQueue<>((a, b) -> (a.val - b.val));
        for (ListNode node : lists) {
            if (node != null)
                minheap.add(node);
        }
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while (!minheap.isEmpty()) {
            ListNode smallest = minheap.poll();
            curr.next = smallest;
            curr = curr.next;
            if (smallest.next != null) {
                minheap.add(smallest.next);
            }
        }
        return dummy.next;
    }
}

https://leetcode.com/problems/top-k-frequent-elements/description/
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        Queue<Integer> minheap = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
        for (int num : map.keySet()) {
            minheap.add(num);
            if (minheap.size() > k) {
                minheap.poll();
            }
        }
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = minheap.poll();
        }
        return res;
    }
}

https://leetcode.com/problems/find-median-from-data-stream/description/
class MedianFinder {
    Queue<Integer> leftMaxHeap;
    Queue<Integer> rightMinHeap;
    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>((a, b) -> (b - a));
        rightMinHeap = new PriorityQueue<>();
    }
    public void addNum(int num) {
        leftMaxHeap.add(num);
        rightMinHeap.add(leftMaxHeap.poll());
        if (leftMaxHeap.size() < rightMinHeap.size()) {
            leftMaxHeap.add(rightMinHeap.poll());
        }
    }
    public double findMedian() {
        if (leftMaxHeap.size() > rightMinHeap.size()) {
            return leftMaxHeap.peek();
        }
        return (leftMaxHeap.peek() + rightMinHeap.peek()) / 2.0;
    }
}

