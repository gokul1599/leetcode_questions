// 3842. Toggle Light Bulbs (Easy)
// https://leetcode.com/problems/toggle-light-bulbs/
// Language: Java | Accepted: Dec 31, 2026 11:54

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int count[]=new int[101];
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            int bulb=bulbs.get(i);
            count[bulb]++;
        }
        ArrayList<Integer> result=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(count[i]%2==1){
                result.add(i);
            }
        }
        return result;

    }
}