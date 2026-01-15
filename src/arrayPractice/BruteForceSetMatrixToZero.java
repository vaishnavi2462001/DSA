package arrayPractice;

public class BruteForceSetMatrixToZero {
	public static void setrow(int a[][], int i, int m) {
		for(int k=0;k<m;k++) {
			if(a[i][k]!=0) {
				a[i][k]=-1;
			}
		}
	}
	public static void setcol(int a[][], int j, int n) {
		for(int k=0;k<n;k++) {
			if(a[k][j]!=0) {
				a[k][j]=-1;
			}
		}
	}

	public static void main(String[] args) {
		int a[][]= { {1,0,1},
				    {1,1,1},
				    {1,0,1} };
		int m=a.length;
		int n=a[0].length;
		
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				if(a[i][j]==0) {
					setrow(a,i,m);
					setcol(a, j, n);
				}
			}
		}
		
		
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				if(a[i][j]==-1) {
					a[i][j]=0;
				}
			}
		}
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
			
			}
		

	}

}
