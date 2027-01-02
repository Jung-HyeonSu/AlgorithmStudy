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

		Arrays.sort(arr);
		int left = 0;
		int right = N-1;
		int max = Integer.MAX_VALUE;
		int a = 0;
		int b= 0;
		while(left<right){
			int sum = arr[left] + arr[right];
			if(max > Math.abs(sum)) {
				max = Math.abs(sum);
				a = arr[left];
				b = arr[right];
			}
			if(sum > 0) right--;
			else left++;
		}
		System.out.println(a +" "+ b);
	}
}