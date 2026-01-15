package arrayPractice;
import java.util.*;

public class BrutforceUnionOfSortedArrays {
	public static void main(String[] args) {
		int a[]= {1,2,11,22,22,44};
		int b[]= {1,22,33,33};
		Set<Integer>s=new HashSet<>();  //set contains unique value
		//adding both arrays to set
		for(int i=0;i<a.length;i++) {
			s.add(a[i]);
		}
		for(int i=0;i<b.length;i++) {
			s.add(b[i]);
		}
		
		//adding set values to union array
		int n=s.size();
		int union[]=new int[n];
		int start=0;
		for(int i:s) {
			union[start]=i;
			start++;
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(union[i]+" ");
		}
	}

}

