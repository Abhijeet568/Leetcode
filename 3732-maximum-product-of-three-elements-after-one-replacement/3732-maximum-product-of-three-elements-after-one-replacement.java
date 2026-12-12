class Solution {
    public long maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
    if(nums[i]<0){
        nums[i]= Math.abs(nums[i]);

    }
    if (nums[i] >= max) {
        smax = max;
        max = nums[i];
    }
    else if (nums[i] > smax && nums[i] != max) {
        smax = nums[i];
    }
}

System.out.println(max+":"+smax);
   return (long) max * smax * 100000L;
    

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna