package arrayPractice;
import java.util.*;
public class OptimalSubarrayCountEqualK {

	public static void main(String[] args) {
		int a[]= {1, 2, 0, 3, 0, 4};
		int k=3;
		Map<Integer, Integer> map=new HashMap<>();
		int count=0;
		int prefsum=0;
		map.put(0, 1);
		for(int i=0;i<a.length;i++) {
			prefsum=prefsum+a[i];
			int left=prefsum-k;
			count =count+map.getOrDefault(left, 0);//how many initial prefix sums can be removed at front
			map.put(prefsum, map.getOrDefault(prefsum, 0)+1); //update prefsum count in hashmap
			
		}
		System.out.println(count);
		

	}

}
