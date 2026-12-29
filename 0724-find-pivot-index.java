// 724. Find Pivot Index (Easy)
// https://leetcode.com/problems/find-pivot-index/
// Language: Java | Accepted: Dec 27, 2026 23:25

class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        long totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }
        long leftsum=0;
        for(int i=0;i<n;i++){
            long rightsum=totalsum-leftsum-nums[i];
            if(leftsum==rightsum){
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}