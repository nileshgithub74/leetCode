class Solution {
    public int longestConsecutive(int[] arr) {
        int n = arr.length;
        HashSet<Integer> set = new HashSet<>();

        for(int x :arr){
            set.add(x);
        }
        int maxCount =0;

        for(int x :set){
            if(!set.contains(x-1)){
                int nums =x;
                int count =1;

                while(set.contains(nums+1 )){
                    count++;
                    nums++;
                }
                maxCount = Math.max(maxCount, count);
            }

        }

      
     
        return maxCount;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna