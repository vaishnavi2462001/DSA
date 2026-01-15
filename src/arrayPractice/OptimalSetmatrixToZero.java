package arrayPractice;

public class OptimalSetmatrixToZero {

	public static void main(String[] args) {
		int a[][]= {{1, 0, 11},
				{10, 99, 7},
				{80, 1, 66}
		};
		int m=a.length;
		int n=a[0].length;
		boolean row=false;
		boolean col=false;
		
		//if first row and col is having any one zero then boolean becomes true
		for(int i=0;i<m;i++) {
			if(a[0][i]==0) {
				row=true;
			}
		}
		for(int j=0;j<n;j++) {
			if(a[j][0]==0) {
				col=true;
			}
		}
		
		//exclude first row and col and check with rest elements
		for(int i=1;i<m;i++) {
			for(int j=1;j<n;j++) {
				if(a[i][j]==0) {
					a[0][j]=0;
					a[i][0]=0;
				}
			}
		}
		
		for(int i=1;i<m;i++) {
			for(int j=1;j<n;j++) {
				if((a[0][j]==0 )||(a[i][0]==0)) {
					a[i][j]=0;
				}
			}
		}
		if(row==true) {
			for(int i=0;i<m;i++) {
				a[0][i]=0;
			}
		}
		if(col==true) {
			for(int j=0;j<n;j++) {
				a[j][0]=0;
			}
		}
		
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(a[i][j] +" ");
			}
			System.out.println();
		}

	}

}
