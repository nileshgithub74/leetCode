class Solution {
    public int removeDuplicates(int[] arr) {
        int index =1;
        int n =arr.length;
       
       for(int i=1; i< n; i++){
        if(arr[i] != arr[i-1]){
            arr[index++] = arr[i];
        }
       }
        return index;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna