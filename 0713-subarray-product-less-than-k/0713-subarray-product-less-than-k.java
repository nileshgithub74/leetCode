class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {

        if (k <= 1) {
            return 0;
        }

        int count = 0;
        int n = nums.length;
        int left = 0;
        int product = 1;

        for (int i = 0; i < n; i++) {
            product *= nums[i];

            while (product >= k) {
                product = product / nums[left];
                left++;
            }

            count += i - left + 1;

        }

        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna