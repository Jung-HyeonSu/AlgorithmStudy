import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int[] arr = new int[N];
		st = new StringTokenizer(br.readLine());
		for(int i=0; i<N; i++){
			arr[i] = Integer.parseInt(st.nextToken());
		}
		st = new StringTokenizer(br.readLine());
		int x = Integer.parseInt(st.nextToken());

		Arrays.sort(arr);
		int left = 0;
		int right = N-1;
		int count = 0;
		while(left<right){
			if(arr[left] + arr[right] == x) {
				count++;
				left++;
				right--;
			}
			else if(arr[left] + arr[right] > x) right--;
			else left++;
		}
		System.out.println(count);
	}
}