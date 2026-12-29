// 1014. Best Sightseeing Pair (Medium)
// https://leetcode.com/problems/best-sightseeing-pair/
// Language: Java | Accepted: Dec 28, 2026 00:22

class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        int maxLeft = values[0];
        int maxScore = 0;

        for (int i = 1; i < values.length; i++) {
            int val = values[i];
            int currentScore = maxLeft + val - i;
            if (currentScore > maxScore) {
                maxScore = currentScore;
            }
            int currentLeft = val + i;
            if (currentLeft > maxLeft) {
                maxLeft = currentLeft;
            }
        }

        return maxScore;
    }
}