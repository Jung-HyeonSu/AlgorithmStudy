import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        int answer = 1;
        Map<String, Integer> check = new HashMap<>();
        for(int i=0; i<clothes.length; i++){
            check.put(clothes[i][1], check.getOrDefault(clothes[i][1], 0)+1);
        }
        for(Map.Entry<String, Integer> e : check.entrySet()){
            answer *= e.getValue() + 1;
        }
        return answer - 1;
    }
}