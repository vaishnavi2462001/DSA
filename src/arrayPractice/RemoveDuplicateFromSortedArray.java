package arrayPractice;

public class RemoveDuplicateFromSortedArray {

	public static void main(String[] args) {
		//brute force method is to move each element in stack , if the element matches with prev inserted element
		//then do not push, move to next element and later print the stack elements from bottom
		//time complexity - for going through array and inserting takes - n log n and printing the stack element is n - n+nlogn
		
		
		int[] a= {1,2,2,3,4,4};
		int n=a.length;
		int i=0;
			for(int j=1;j<n;j++) {
				if(a[i]!=a[j]) {
					a[i+1]=a[j];
					i++;
				}
			}
	
	System.out.println("new size "+(i+1));
	for(int k=0;k<(i+1);k++) {
		System.out.println(a[k]);
	}
}
}
