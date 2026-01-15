package arrayPractice;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class BetterMethodForMajority {

	public static void main(String[] args) {
		int a[]= {1, 1, 2, 1, 1,3};
		int n=a.length;
		int count=0;
		
		Map<Integer, Integer>map=new HashMap<>();
		for(int i=0;i<n;i++) {
			map.put(a[i],map.getOrDefault(a[i], 0) + 1);
		}
		boolean found=false;
	   for(Entry<Integer, Integer> i:map.entrySet()) {
		   if(i.getValue()>n/2) {
			   found=true;
			   System.out.println("the element is "+i.getKey());
		   }
	   }
		if(found==false) {
			System.out.println("there is no majority element");
		}
	}

}
