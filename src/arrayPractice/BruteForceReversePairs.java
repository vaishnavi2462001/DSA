package arrayPractice;

public class BruteForceReversePairs {

	public static void main(String[] args) {
		int a[]= {1, 2, 1, 22, 23, 4};
		int n=a.length;
		int count=0;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(a[i]>2*a[j]) {
					count++;
					System.out.println(a[i]+" "+a[j]);
				}
			}
		}
		System.out.println(count);

	}

}
