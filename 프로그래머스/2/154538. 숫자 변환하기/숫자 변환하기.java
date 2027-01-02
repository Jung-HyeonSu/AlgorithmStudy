import java.util.*;
class Solution {
    public int solution(int x, int y, int n) {
        Queue<int[]> q = new LinkedList<>();
        boolean[] visited = new boolean[y+1];
        q.add(new int[]{x, 0});
        while(!q.isEmpty()){
            int[] cur = q.poll();
            int curX = cur[0];
            int result = cur[1];
            if(curX == y) return result;
            visited[curX] = true;
            int[] nextValues = {curX * 3, curX * 2, curX + n};
            for(int i : nextValues){
                if(i > y || visited[i]) continue;
                visited[i] = true;
                q.add(new int[]{i, result + 1});
            }
        }
        return -1;
    }
}