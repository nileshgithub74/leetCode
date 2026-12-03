class Solution {
    static int[] dp;

    public int solve(int[] arr, int n) {

        if (n <= 0) {
            return 0;
        }

        if (dp[n - 1] != -1) {
            return dp[n - 1];
        }

        int rob = arr[n - 1] + solve(arr, n - 2);
        int notrob = solve(arr, n - 1);

        return dp[n - 1] = Math.max(rob, notrob);

    }

    public int rob(int[] nums) {
        int n = nums.length;
        dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return solve(nums, n);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna