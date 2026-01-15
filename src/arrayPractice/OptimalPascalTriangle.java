package arrayPractice;

public class OptimalPascalTriangle {

	public static void main(String[] args) {
		int rows=5;
		int a[][]=new int[rows][rows];
		
		for(int n=0;n<rows;n++) {
			int intial=1;
			for(int r=0;r<=n;r++) {
				a[n][r]=intial;
				intial=intial*(n-r)/(r+1);
			}
		}
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		
		
	}

}
