class Solution {
    // public  swap(int[] arr, int i, int j) {
    //     int temp = arr[i];
    //     arr[i] = arr[j];
    //     arr[j] = temp;
    // }

    public void moveZeroes(int[] nums) {
        int n = nums.length;
    
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
               int temp = nums[i];
               nums[i] = nums[index];
               nums[index] = temp;
               index++;

            }
        }
        

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna