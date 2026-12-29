// 3894. Traffic Signal Color (Easy)
// https://leetcode.com/problems/traffic-signal-color/
// Language: Java | Accepted: Dec 27, 2026 17:17

class Solution {
    public String trafficSignal(int timer) {
        if(timer==0){
            return "Green";
        }
        else if(timer==30){
            return "Orange";
        }
        else if(timer >30 && timer<=90){
            return "Red";
        }
        return "Invalid";
    }
}