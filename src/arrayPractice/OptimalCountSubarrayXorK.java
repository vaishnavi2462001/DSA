package arrayPractice;
import java.util.*;
public class OptimalCountSubarrayXorK {

	public static void main(String[] args) {
		int a[] = { 4, 2, 2, 6, 4, 1, -9 };
		int k=6;
		int n=a.length;
		Map<Integer, Integer>map=new HashMap<>();
		map.put(0, 1);
		int prexor=0;
		int count=0;
		for(int i=0;i<n;i++) {
			prexor=prexor^a[i];
			int left=prexor^k;
			count=count+map.getOrDefault(left, 0);
			map.put(prexor, map.getOrDefault(prexor, 0)+1);
			
		}
		System.out.println(count);

	}

}
