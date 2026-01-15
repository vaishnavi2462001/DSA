package arrayPractice;

public class BruteForceCountSubarraySumEqualK {

	public static void main(String[] args) {
		int a[]= {1, 0, -8, 8, 7, -77, 2, 1,5,1};
		int k=7;
		int count=0;
		for(int i=0;i<a.length;i++) {
			int sum=0;
			for(int j=i;j<a.length;j++) {
				sum=sum+a[j];
				if(sum==k) {
					count++;
				}
			}
			
		}
		System.out.println(count);

	}

}
