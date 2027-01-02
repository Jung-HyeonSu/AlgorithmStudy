import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		Queue<int[]> q = new LinkedList<>();
		boolean[] visited = new boolean[100001];

		q.add(new int[]{N, 0});
		visited[N] = true;
		while(!q.isEmpty()){
			
			int[] cur = q.poll();
			int where = cur[0];
			int count = cur[1];
			if(where == M) {
				System.out.println(count);
				return;
			}
			int[] add = {where * 2, where + 1, where - 1};
			for(int i=0; i<3; i++){
				if(add[i] < 0 || add[i] > 100000 || visited[add[i]]) continue;
				visited[add[i]] = true;
				q.add(new int[]{add[i], count+1});
			}
		}
		
		System.out.println(-1); 
	}

}