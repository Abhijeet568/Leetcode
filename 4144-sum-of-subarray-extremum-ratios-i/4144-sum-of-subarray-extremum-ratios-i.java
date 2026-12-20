class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;
        for(int i = 0;i<n;i++){
            int mx = nums[i];
            int mn = nums[i];

            for(int j = i;j<n;j++){
                mx = Math.max(mx,nums[j]);
                mn = Math.min(mn,nums[j]);

                ans+=(double)mx/mn;
                
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna