package arrayPractice;

import java.util.*;
import java.util.Map.Entry;

public class BetterMethodMajorityIII {

	public static void main(String[] args) {
		int a[]= {1, 2, 1, 2, 1, 4, 5, 1};
		int n=a.length;
		Map<Integer, Integer>map=new HashMap<>();
		
		for(int i=0;i<n;i++) {
			map.put(a[i], map.getOrDefault(a[i], 0)+1);
		}
		
		//printing map 
//		for(Entry<Integer, Integer>i:map.entrySet()) {
//			System.out.print(i.getKey()+" "+i.getValue());
//			System.out.println();
//		}
		
		boolean flag=false;
		for(Entry<Integer, Integer>i:map.entrySet()) {
			if(i.getValue()>n/3) {
				flag=true;
				System.out.println("majority element is"+i.getKey());
			}
		}
		if(flag==false) {
			System.out.println("there is no majority element");
		}

	}

}
