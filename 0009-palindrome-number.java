// 9. Palindrome Number (Easy)
// https://leetcode.com/problems/palindrome-number/
// Language: Java | Accepted: Dec 29, 2026 22:00

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0 || (x%10==0 && x!=0)){
            return false;
        }
        int reverse=0;
        while(x>reverse){
            reverse=reverse*10+x%10;
            x=x/10;
        }
        return x==reverse || x==reverse /10;
    }
}