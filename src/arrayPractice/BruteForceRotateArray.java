package arrayPractice;

public class BruteForceRotateArray {

	public static void main(String[] args) {
		int a[][]= {{1, 2, 3},
				{1,11, 222},
				{9, 8, 7}

	};
		
		int m=a.length;
		int n=a[0].length;
		int res[][]=new int[m][n];
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				res[j][(m-1)-i]=a[i][j];
			}
		}

		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(res[i][j]+" ");
			}
			System.out.println();
		}
}
}
