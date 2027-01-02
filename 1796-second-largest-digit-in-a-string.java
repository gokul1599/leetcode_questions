// 1796. Second Largest Digit in a String (Easy)
// https://leetcode.com/problems/second-largest-digit-in-a-string/
// Language: Java | Accepted: Jan 02, 2027 11:38

class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                int digit= ch-'0';
                if(digit>first){
                    second=first;
                    first=digit;
                }
                else if(digit<first && digit>second){
                    second=digit;
                }
            }
        }
        return second;
    }
}