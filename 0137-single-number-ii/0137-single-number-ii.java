class Solution {
    public int singleNumber(int[] arr) {
        int n = arr.length;

        HashMap<Integer, Integer> map  = new HashMap<>();

        for(int x : arr){
            map.put(x, map.getOrDefault(x,0) + 1);
        }     

        for(var e : map.entrySet()){
            if(e.getValue() ==1){
                return e.getKey();
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna