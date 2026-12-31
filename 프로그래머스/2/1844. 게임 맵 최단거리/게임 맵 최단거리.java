import java.util.*;

class Solution {
    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, 1, 0, 0};
    public int solution(int[][] maps) {
        int w = maps.length;
        int h = maps[0].length;
        boolean[][] visited = new boolean[w][h];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0,0,1});
        visited[0][0] = true;
        while(!q.isEmpty()){
            int cur[] = q.poll();
            int x = cur[0];
            int y = cur[1];
            int dist = cur[2];
            
            if(x == w - 1 && y == h - 1){
                return dist;
            }
            for(int i=0; i<4; i++){
                int wx = x + dx[i];
                int wy = y + dy[i];
                
                if(wx < 0 || wy < 0  || wx >= w || wy >= h) continue;
                if(visited[wx][wy] == true || maps[wx][wy] == 0) continue;
                visited[wx][wy] = true;
                q.add(new int[]{wx, wy, dist + 1});
            }
        }
        
        return -1;
    }
}