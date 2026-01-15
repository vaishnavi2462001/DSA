package arrayPractice;

public class CheckSortedOrNot {

	public static void main(String[] args) {
		
		int[] a= {1,11,2,22,3};
		int n=a.length;
		for(int i=1;i<n;i++) {
			if(a[i]>=a[i-1]) {
				
			}
			else {
				System.out.println("false");
			}
		}
		

	}

}
