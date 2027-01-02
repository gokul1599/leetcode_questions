// 14. Longest Common Prefix (Easy)
// https://leetcode.com/problems/longest-common-prefix/
// Language: Java | Accepted: Dec 31, 2026 12:38

class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n=strs.length;
        int m= strs[0].length();
        String ans="";
        for(int i=0;i<m;i++){
            char ch=strs[0].charAt(i);
            for(int j=1;j<n;j++){
                if(i>=strs[j].length() || strs[j].charAt(i) !=ch){
                    return ans;
                }
            }
            ans=ans+ch;
        }

        return ans;
    }
}