class Solution {
   public int lengthOfLongestSubstring(String s) {
     
     int n = s.length(),maxLen = 0;
     for(int i = 0;i < n;i++)
     {   
        int[] hash = new int[256]; int currLen = 0;
        for(int j = i;j < n;j++)
        { 
              if(hash[s.charAt(j)] == 1)
              {
                break;
              }

              currLen = j - i + 1;
              maxLen = Math.max(maxLen,currLen);

              hash[s.charAt(j)] = 1; 


        }
     }
     return maxLen; 
   }
}
