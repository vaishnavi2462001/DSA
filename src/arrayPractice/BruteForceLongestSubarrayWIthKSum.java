package arrayPractice;

public class BruteForceLongestSubarrayWIthKSum {

	public static void main(String[] args) {
		//intial length of that result subarray is 0
		//keep both pointers from start
		//pointer i remains at start only and j moves till end of the array and then i increment and j starts from i again
		//when moving j everytime, we are calculating the sum of elements from i to j 
		//when the sum==k then we are storing into max length and everytime, we take maximum value of len
		
		int a[] = { 2,0,0,3 };
		int k=3;
		int len=0;
//		for(int i=0;i<a.length;i++) {      O(n^3) approach
//			for(int j=i;j<a.length;j++) {
//				int sum=0;
//				for(int n=i;n<=j;n++) {
//					sum=sum+a[n];
//				}
//				if(sum==k) {
//					len=Math.max(len, j-i+1);
//				}
//			}
//		}
//		System.out.println(len);
		
		
		for(int i=0;i<a.length;i++) {     //O(n^2) approach
			int sum=0;
			for(int j=i;j<a.length;j++) {
				sum=sum+a[j];
			
			if(sum==k) {
				len=Math.max(len, j-i+1);
			}
			}
		}
		System.out.println(len);
		

	}

}
