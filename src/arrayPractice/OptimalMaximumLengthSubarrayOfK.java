package arrayPractice;

import java.util.HashMap;
import java.util.Map;

public class OptimalMaximumLengthSubarrayOfK {

	public static void main(String[] args) {
		//initially points i and j at start and j moves on and i stays there
		//and adds values from i to jth position from start
		//if sum matches with k then we store len value
		//if len values increases than k while moving j pointer then increment i position
		//if j reaches end then check with i for rest elements
	
		
		int a[]= {1, 2, 3, 2, 1, 2, 1, 0, 1, 2};
		int k=5;
		int n=a.length;
		Map<Integer, Integer>map=new HashMap<>();
		int len=0;
		int sum=0;
		for(int i=0;i<n;i++) {
			sum=sum+a[i];
			if(sum==k) {
				len=i+1;
			}
			if(map.containsKey(sum-k)) {
				len=Math.max(len, i-(map.get(sum-k)));
			}
			map.putIfAbsent(sum, i);
		}
		
		System.out.println(len);
		
		

	}

}
