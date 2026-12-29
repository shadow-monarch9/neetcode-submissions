class Solution {
   public int lengthOfLongestSubstring(String s) {
      int[] hash = new int[256];

      Arrays.fill(hash,-1);

      int l = 0, r = 0,n = s.length(), currLen = 0, maxLen = 0;

      while(r < n)
      {
        if(hash[s.charAt(r)] != -1)
        {
          if(hash[s.charAt(r)] >= l)  
           l = hash[s.charAt(r)] + 1; 
        }
        
        hash[s.charAt(r)] = r;

        currLen = r - l + 1;
        maxLen = Math.max(currLen, maxLen);
        r++;

      }

      return maxLen;
    }
}
