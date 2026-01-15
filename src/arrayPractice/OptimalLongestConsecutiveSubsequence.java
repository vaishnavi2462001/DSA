package arrayPractice;

import java.util.HashSet;
import java.util.Set;

public class OptimalLongestConsecutiveSubsequence {

	public static void main(String[] args) {
		int a[]= {1, 2, 3,11, 11, 0,2,4};
		int n =a.length;
		int longest=1;
		Set<Integer>set=new HashSet<>();
		
		for(int i=0;i<n;i++) {
			set.add(a[i]);
		}
		for(int i:set) {
			if(!set.contains(i-1)) {
				int count=1;
				int x=i;
			
			while(set.contains(x+1)) {
				count=count+1;
				x=x+1;
			}
			longest=Math.max(count, longest);
			}
		}
		System.out.println(longest);
	}

}
