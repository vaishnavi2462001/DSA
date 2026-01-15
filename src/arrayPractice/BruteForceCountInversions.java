package arrayPractice;

public class BruteForceCountInversions {

	public static void main(String[] args) {
		int[] a= {5, 1, 2, 5, 4 ,0};
		int count=0;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					count++;
				}
			}
		}
		System.out.println(count);

	}

}
