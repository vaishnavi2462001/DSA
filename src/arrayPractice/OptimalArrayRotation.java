package arrayPractice;

public class OptimalArrayRotation {

	public static void main(String[] args) {
		int[][] a= {{1,2,3,4},
				{5,6,7,8},
				{11,12,13,14},
				{15,16,17,18}};
		int m=a.length;
		int n=a[0].length;
		//transpose matrix
		for(int i=0;i<m;i++) {
			for(int j=i+1;j<n;j++) {
				int temp=a[i][j];
				a[i][j]=a[j][i];
				a[j][i]=temp;
			}
		}
		
		//reverse rows in the matrix
		for(int i=0;i<n;i++) {             //swap elements using start and end pointers
			int start=0;
 			int end=a[i].length-1;
			while(start<end) {
         	int temp=a[i][start];
			a[i][start]=a[i][end];
			a[i][end]=temp;
			start++;
			end--;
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
