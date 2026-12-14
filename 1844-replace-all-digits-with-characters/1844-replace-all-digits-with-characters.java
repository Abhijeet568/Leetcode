class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();

        for(int i = 0;i<s.length();i++){
            if(i%2==0){
                ans.append(s.charAt(i));
            }
            else{
                char prev = s.charAt(i-1);
                int num = s.charAt(i)-'0';
                char ch = (char)(prev+num);
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna