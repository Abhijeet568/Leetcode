class Solution {
    public String decryptMessage(String s) {
        StringBuilder sb = new StringBuilder();
      for(String token : s.split(" ")){
          int hash = token.indexOf('#');
          int shift = Integer.parseInt(token.substring(hash+1)) %26;
          if(sb.length()>0) sb.append(' ');
          for(int i = 0;i<hash;i++){
              sb.append((char)('a'+(token.charAt(i)-'a'-shift+26)%26));
          }
      }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna