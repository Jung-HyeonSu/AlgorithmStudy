import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        Map<String, Integer> count = new HashMap<>();
        for(String s: participant){
            count.put(s, count.getOrDefault(s, 0)+1);
        }
        for(String s: completion){
            count.put(s, count.get(s)-1);
        }
        for (String key : count.keySet()) {
            if (count.get(key) != 0) {
                return key;
            }
        }
        return "";
    }
}