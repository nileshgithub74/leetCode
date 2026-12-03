class Solution {
    static int[] dp;

    public int solve(int n, int[] arr) {
        if (n <= 1) {
            return 0;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        int oneStep = solve(n - 1, arr) + arr[n - 1];

        int twoStep = solve(n - 2, arr) + arr[n - 2];

        return dp[n] = Math.min(oneStep, twoStep);
    }

    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return solve(n, cost);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna