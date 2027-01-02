import java.util.*;

class Solution {
    static final int[] dx = {0, 0, -1, 1};
    static final int[] dy = {-1, 1, 0, 0};

    public int[] solution(String[] maps) {
        int w = maps.length;
        int h = maps[0].length();
        List<Integer> list = new ArrayList<>();
        boolean[][] visited = new boolean[w][h];
        Queue<int[]> q = new LinkedList<>();

        for(int i=0; i<w; i++){
            for(int j=0; j<h; j++){
                if(maps[i].charAt(j) == 'X' || visited[i][j]) continue;

                // 새로운 섬 발견
                visited[i][j] = true;
                q.add(new int[]{i, j});
                int days = 0;

                while(!q.isEmpty()){
                    int[] cur = q.poll();
                    int x = cur[0];
                    int y = cur[1];
                    days += maps[x].charAt(y) - '0';

                    for(int k=0; k<4; k++){
                        int wx = x + dx[k];
                        int wy = y + dy[k];
                        if(wx < 0 || wy < 0 || wx >= w || wy >= h) continue;
                        if(visited[wx][wy] || maps[wx].charAt(wy) == 'X') continue;
                        visited[wx][wy] = true;
                        q.add(new int[]{wx, wy});
                    }
                }

                // 섬 하나 탐색 끝
                list.add(days);
            }
        }

        if(list.isEmpty()) return new int[]{-1};
        Collections.sort(list);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}