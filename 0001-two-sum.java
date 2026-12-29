// 1. Two Sum (Easy)
// https://leetcode.com/problems/two-sum/
// Language: Java | Accepted: Dec 28, 2026 15:05

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}