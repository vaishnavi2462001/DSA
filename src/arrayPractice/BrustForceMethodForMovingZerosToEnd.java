package arrayPractice;

public class BrustForceMethodForMovingZerosToEnd {

	public static void main(String[] args) {
		int a[] = {1,22,0,1,0,0,33};
	    int	n=a.length;
		// store non zero in temp array
		int temp[]=new int[n];
		int m=0;  //temp array start index
		for(int i=0;i<n;i++) {
			if(a[i]!=0) {
			temp[m]=a[i];
			m++;
		  }
		}
		
		//add temp array at the beginning of the original array

		for(int i=0;i<temp.length;i++) {
			a[i]=temp[i];
		}
		
		//fill rest elements with zero
		int k=temp.length; 
		for(int i=k;i<n;i++) {
			a[i]=0;
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}

	}

}
