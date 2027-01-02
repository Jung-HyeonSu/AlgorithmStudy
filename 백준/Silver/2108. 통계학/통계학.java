import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int[] arr = new int[N];
		int sum = 0;
		for(int i=0; i<N; i++){
			st = new StringTokenizer(br.readLine());
			arr[i] = Integer.parseInt(st.nextToken());
			sum += arr[i];
		}

		System.out.println(Math.round((double)sum/N));

		Arrays.sort(arr);
		System.out.println(arr[N/2]);

		HashMap<Integer, Integer> map = new HashMap<>();
		for(int i : arr){
			map.put(i, map.getOrDefault(i, 0) + 1);
		}
		int max = Collections.max(map.values());
		List<Integer> list = new ArrayList<>();
		for(int i : map.keySet()){
			if(max == map.get(i)){
				list.add(i);
			}
		}
		Collections.sort(list);
		if(list.size() != 1) System.out.println(list.get(1));
		else System.out.println(list.get(0));

		System.out.println(arr[N-1] - arr[0]);
	}
}