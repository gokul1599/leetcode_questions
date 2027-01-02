// 1588. Sum of All Odd Length Subarrays (Easy)
// https://leetcode.com/problems/sum-of-all-odd-length-subarrays/
// Language: Java | Accepted: Jan 01, 2027 16:17

class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int sum=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            int count=(i+1)*(n-i);
            int oddcount=(count+1)/2;
            sum+=arr[i]*oddcount;
        }
        return sum;
    }
}