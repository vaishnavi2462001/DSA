package arrayPractice;

public class OptimalMerge2SortedArrays {

	public static void main(String[] args) {
		int a[]= {1, 2, 11, 99};
		int b[]= {-8,0,1,2,11,11,22};
		int n=a.length;
		int m=b.length;
		int c[]=new int[n+m];
		int i=0;
		int j=0;
		int start=0;
		while(i<n && j<m) {
			if(a[i]<=b[j]) {
				c[start]=a[i];
				start++;
				i++;
			}
			else {
				c[start]=b[j];
				start++;
				j++;
			}
		}
		while(i<n) {
			c[start]=a[i];
			start++;
			i++;
			
		}
		while(j<m) {
			c[start]=b[j];
			start++;
			j++;
		}
		
		for(int k=0;k<n+m;k++) {
			if(k<n) {
				a[k]=c[k];
			}
			else {
				b[k-n]=c[k];
			}
		}
		
		for(int k=0;k<n;k++) {
			System.out.print(a[k]+" ");
		}
		System.out.println();
		for(int k=0;k<m;k++) {
			System.out.print(b[k]+" ");
		}

	}

}
