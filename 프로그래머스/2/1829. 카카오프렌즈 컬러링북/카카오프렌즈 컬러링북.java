import java.util.*;

class Solution {
    static final int[] dx = {0, 0, -1, 1};
    static final int[] dy = {-1, 1, 0, 0};
    
    public int[] solution(int m, int n, int[][] picture) {
        int numberOfArea = 0;
        int maxSizeOfOneArea = 0;

        int[] answer = new int[2];
        boolean[][] visited = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(picture[i][j] == 0 || visited[i][j]) continue;
                q.add(new int[]{i, j});
                visited[i][j] = true;
                numberOfArea++;
                int size = 0;
                while(!q.isEmpty()){
                    int[] cur = q.poll();
                    size++;
                    for(int k=0; k<4; k++){
                        int wx = cur[0] + dx[k];
                        int wy = cur[1] + dy[k];
                        if(wx < 0 || wy < 0 || wx >= m || wy >= n) continue;
                        if(visited[wx][wy] == true || picture[i][j] != picture[wx][wy]) continue;
                        
                        visited[wx][wy] = true;
                        q.add(new int[]{wx, wy});
                    }
                }
                maxSizeOfOneArea = Math.max(maxSizeOfOneArea, size);
                
            }
        }
        
        answer[0] = numberOfArea;
        answer[1] = maxSizeOfOneArea;
        return answer;
    }
}