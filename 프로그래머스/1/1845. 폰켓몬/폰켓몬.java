import java.util.*;

class Solution {
    public int solution(int[] nums) {
        int answer = 0;
        Map<Integer, Integer> count = new HashMap<>();
        for(int i : nums){
            count.put(i, count.getOrDefault(i, 0)+1);
        }

        return count.size() < nums.length/2 ? count.size() : nums.length/2;
    }
}