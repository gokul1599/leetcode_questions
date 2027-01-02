// 1791. Find Center of Star Graph (Easy)
// https://leetcode.com/problems/find-center-of-star-graph/
// Language: Java | Accepted: Dec 31, 2026 11:33

class Solution {
    public int findCenter(int[][] edges) {
         int first=edges[0][0];
         int second=edges[0][1];
        int ans=0;
        if(edges[1][0] ==first || edges[1][1]==first){
            ans=first;
        }
        else{
            ans=second;
        }
        return ans ;
    }
}