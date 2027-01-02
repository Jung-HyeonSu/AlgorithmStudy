import java.io.*;
import java.util.*;

public class Main {
	static int N;
	static int a;
	static int b;
	static boolean[] visited;
	static int count = 0;
	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int[] nan = new int[9];
		int sum = 0;
		for(int i=0; i<9; i++){
			StringTokenizer st = new StringTokenizer(br.readLine());
			nan[i] = Integer.parseInt(st.nextToken());
			sum += nan[i];
		}

		Arrays.sort(nan);
		for(int i=0; i<9; i++){
			for(int j=1; j<9; j++){
				if(sum -nan[i]-nan[j] == 100){
					a = i;
					b = j;
				}
			}
			
		}

		for(int i=0; i<9; i++){
			if(i != a && i != b){
				System.out.println(nan[i]); 
			}
		}

	}
}