QUESTION: 70. Climbing Stairs
LINK: https://leetcode.com/problems/climbing-stairs/description/ 

class Solution {
    public int climbStairs(int n) {
        // // Array (O(n) space)
        // // Base cases
        // if(n <= 2) return n;

        // // dp[i] = ways to reach step i
        // int[] dp = new int[n + 1];
        // dp[0] = 1;  // 1 way to be at ground
        // dp[1] = 1;  // 1 way to reach step 1

        // for(int i = 2; i <= n; i++)
        // {
        //     dp[i] = dp[i-1] + dp[i-2];
        // }
        // return dp[n];

        // solution 2: O(1) space optimized
        if(n <= 2) return n;

        int prev2 = 1;  // ways to reach step 0
        int prev1 = 1;  // ways to reach step 1

        for(int i = 2; i <= n; i++)
        {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}