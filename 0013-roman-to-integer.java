// 13. Roman to Integer (Easy)
// https://leetcode.com/problems/roman-to-integer/
// Language: Java | Accepted: Dec 29, 2026 22:17

class Solution {
    public int romanToInt(String s) {
        int total=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            int curr=value(s.charAt(i));
            if(i+1<n && curr<value(s.charAt(i+1))){
                total-=curr;
            }
            else{
                total+=curr;
            }
        }
        return total;
    }
    int value(char c){
        if(c=='I') return 1;
        if(c=='V') return 5;
        if(c=='X') return 10;
        if (c == 'L') return 50;
        if (c == 'C') return 100;
        if (c == 'D') return 500;
        if (c == 'M') return 1000;
        return 0;
    }
}