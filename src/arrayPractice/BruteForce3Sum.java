package arrayPractice;

import java.util.*;

public class BruteForce3Sum {

	public static void main(String[] args) {
		int a[]= {1, 2, 1, 3, 0, 11, 5, -9, 0,-4,8};
		int n=a.length;
		Set<Integer>set=new LinkedHashSet<>();
		for(int i:a) {
			set.add(i);
		}
		Integer[] b=set.toArray(new Integer[0]);
		for(int i=0;i<b.length;i++) {
			System.out.print(b[i]+" ");
		}		
		System.out.println();
		int k=4;
		int count=0;
		int n1, n2, n3;
		for(int i=0;i<b.length;i++) {
			for(int j=i+1;j<b.length;j++) {
				for(int m=j+1;m<b.length;m++ ) {
					if( ((b[i]+b[j]+b[m])==k) && (i != j && j != m && i != m) ) {
						n1=b[i];
						n2=b[j];
						n3=b[m];
						count++;
						System.out.print(n1+" "+n2+" "+n3);
						System.out.println();
					}
				}
			}
			
		}
		System.out.println("number of combinations are"+count);
	}

}
