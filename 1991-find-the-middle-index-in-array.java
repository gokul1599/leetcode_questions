// 1991. Find the Middle Index in Array (Easy)
// https://leetcode.com/problems/find-the-middle-index-in-array/
// Language: Java | Accepted: Dec 27, 2026 23:27

class Solution {
    public int findMiddleIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }
}