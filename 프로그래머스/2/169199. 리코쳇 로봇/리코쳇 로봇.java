import java.util.*;
class Solution {
    static final int[] dx = {0, 0, -1, 1};
    static final int[] dy = {-1, 1, 0, 0};
    
    public int solution(String[] board) {
        int answer = 0;
        int w = board.length;
        int h = board[0].length();
        boolean[][] visited = new boolean[w][h];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<w; i++){
            for(int j=0; j<h; j++){
                if(board[i].charAt(j) == 'R'){
                    visited[i][j] = true;
                    q.add(new int[]{i, j, 0});
                    while(!q.isEmpty()){
                        int[] cur = q.poll();
                        int x = cur[0];
                        int y = cur[1];
                        int dist = cur[2];
                        
                        for(int k=0; k<4; k++){
                            int wx = x;
                            int wy = y;
                            while(true){
                                int nx = wx + dx[k];
                                int ny = wy + dy[k];
                                if(nx < 0 || ny < 0 || nx >= w || ny >= h) break;
                                if(board[nx].charAt(ny) == 'D') break;
                                wx = nx;
                                wy = ny;
                            }
                            if(visited[wx][wy]) continue;
                            if(board[wx].charAt(wy) == 'G') return dist+1;
                            visited[wx][wy] = true;
                            q.add(new int[]{wx, wy, dist+1});
                        }
                    }
                }
            }
        }
        return -1;
    }
}