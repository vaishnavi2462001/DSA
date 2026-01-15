package arrayPractice;

public class OptimalTwoSum {

	public static void main(String[] args) {
		//use 2 pointers
		//i point at start element and j at end element
		//if ith + jth element is not equal to k and smaller than k then increment , if greater then decrement j
		int a[]= {1, 2, 33, 2, 37, 6};
		int k=8;
		int n=a.length;
		int i=0;
		int j=n-1;
		
		while(i<j) {
			
			if(a[i]+a[j]==k) {
				System.out.println("the elements are - "+a[i]+" "+a[j]);
				break;
			}
			if((a[i]+a[j])<k) {
				i++;
			}
			else {
				j--;
			}
		}
		

	}
	

}
