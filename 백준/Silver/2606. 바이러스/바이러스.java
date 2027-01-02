import java.io.*;
import java.util.*;

public class Main {
	static int N;
	static int M;
	static boolean[] visited;
	static int count = 0;
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		st = new StringTokenizer(br.readLine());
		M = Integer.parseInt(st.nextToken());
		visited = new boolean[N+1];
		int[][] graph = new int[M][2];
		for(int i=0; i<M; i++){
			st = new StringTokenizer(br.readLine());
			graph[i][0] = Integer.parseInt(st.nextToken());
			graph[i][1] = Integer.parseInt(st.nextToken());
		}
		dfs(graph, 1);
		
		System.out.println(count-1); 
	}

	public static void dfs(int[][] graph, int cur){
		visited[cur] = true;
		count++;

		for(int i=0; i<M; i++){
			int a = graph[i][0];
			int b = graph[i][1];

			if(a == cur && !visited[b]) dfs(graph, b);
			if(b == cur && !visited[a]) dfs(graph, a);
		}
		
	}

}