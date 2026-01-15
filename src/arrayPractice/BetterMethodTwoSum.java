package arrayPractice;

import java.util.HashMap;
import java.util.Map;

public class BetterMethodTwoSum {

	public static void main(String[] args) {
		//creating a hash map
		//we are taking first element in array and checking is the second element which together gives k value
		//is present in hashmap or not
		//if not then store first element along with index value as key,value
		//increment i and check with next number
		int a[]= {1, 2, 1, 2,22,1};
		int k=3;
		Map<Integer, Integer>map=new HashMap<>();
		int n1;
		int n2;
		for(int i=0;i<a.length;i++) {
			n1=a[0];
			if(map.containsKey(k-n1)) {
				n2=k-n1;
				System.out.print("the 2 elements are - " +n1 +","+ n2);
				return;
			}
			map.put(a[i], i);
			
		}
		System.out.println("no pair combination available");
		
		

	}

}
