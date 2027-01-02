import java.util.*;
class Solution {
    static final int[] dx = {0, 0, -1, 1};
    static final int[] dy = {-1, 1, 0, 0};
    
    public int solution(String[] maps) {
        int answer = 0;
        int w = maps.length;
        int h = maps[0].length();
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[w][h];
        boolean lever = false;
        for(int i=0; i<w; i++){
            for(int j=0; j<h; j++){
                if(maps[i].charAt(j) == 'S'){
                    visited[i][j] = true;
                    q.add(new int[]{i, j, 0});
                    while(!q.isEmpty()){
                        int[] cur = q.poll();
                        int x = cur[0];
                        int y = cur[1];
                        int dist = cur[2];
                        for(int k=0; k < 4; k++){
                            int wx = x + dx[k];
                            int wy = y + dy[k];
                            if(wx < 0 || wy < 0 ||wx >= w || wy >= h) continue;
                            if(visited[wx][wy] || maps[wx].charAt(wy) == 'X') continue;
                            
                            if(!lever){
                                if(maps[wx].charAt(wy) == 'O' || maps[wx].charAt(wy) == 'E'){
                                    visited[wx][wy] = true;
                                    q.add(new int[]{wx, wy, dist+1});
                                }
                                else if(maps[wx].charAt(wy) == 'L'){
                                    lever = true;
                                    visited = new boolean[w][h];
                                    q = new LinkedList<>();
                                    visited[wx][wy] = true;
                                    q.add(new int[]{wx, wy, dist+1});
                                    break;
                                }
                            }
                            else{
                                if(maps[wx].charAt(wy) == 'O' || maps[wx].charAt(wy) == 'S'){
                                    visited[wx][wy] = true;
                                    q.add(new int[]{wx, wy, dist+1});
                                }
                                else if(maps[wx].charAt(wy) == 'E'){
                                    return dist + 1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }
}