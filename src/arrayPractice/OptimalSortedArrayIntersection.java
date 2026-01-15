package arrayPractice;

public class OptimalSortedArrayIntersection {

	public static void main(String[] args) {
		//comparing both the array elements from start
		//if element of a is smaller than element of b while comparing, increment a since there is no match
		//vice versa
		
		
		int a[]= {1,2,11,22,22,22,33,33};
		int b[]= {2,22,22,33,33};
		int i=0;
		int j=0;
		int intersection[]=new int[a.length+b.length];
		int start=0;
		int last;
		while(i<a.length && j<b.length) {
			if(start==0) {
				last=Integer.MIN_VALUE;	
			}
			else {
				last=intersection[start-1];
			}
			if(a[i]<b[j]) {
				i++;
			}
			if(b[j]<a[i]) {
				j++;
			}
			if(a[i]==b[j]) {
				intersection[start]=a[i];
				start++;
			}
				i++;
				j++;
				
		}
		for(int k=0;k<start;k++) {
			System.out.print(intersection[k]+" ");
		}

	}

}
