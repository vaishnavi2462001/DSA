package arrayPractice;

public class OptimalSpiralMatrix {

	public static void main(String[] args) {
		int a[][]= {{1,11,111},
				{2,22,222},
				{3,33,333}
				};
		int m=a.length;
		int n=a[0].length;
		int top=0;
		int left=0;
		int right=m-1;
		int bottom=n-1;
		int res[]=new int[m*n];
		int k=0;
		while(left<=right && top<=bottom) {
		for(int i=left;i<=right;i++) {
			res[k]=a[top][i];
			k++;
		}
		top++;
		for(int i=top;i<=bottom;i++) {
			res[k]=a[i][right];
			k++;
		}
		right--;
		if(top<=bottom) {
		for(int i=right;i>=left;i--) {
			res[k]=a[bottom][i];
			k++;
		}
		}
		bottom--;
		if(left<=right) {
		for(int i=bottom;i>=top;i--) {
			res[k]=a[i][left];
			k++;
		}
		}
		left++;
		}
		
		for(int i=0;i<m*n;i++) {
			
				System.out.print(res[i]+" ");
			}
			System.out.println();
		}
		

	}


