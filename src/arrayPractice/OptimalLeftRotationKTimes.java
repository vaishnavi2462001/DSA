package arrayPractice;

public class OptimalLeftRotationKTimes {
	public static void reverse(int[] a,int start, int end) {
		while(start<=end) {
			int temp=a[start];
			a[start]=a[end];
			a[end]=temp;
			start++;
			end--;
			
		}
	}

	public static void main(String[] args) {
		int[] a= {1,2,3,2,4,5,5,55};
		int k=9;
		int n=a.length;
		k=k%n;
		reverse(a,0,n-k-1);
		reverse(a,n-k,n-1);
		reverse(a,0,n-1);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		
	}

}

