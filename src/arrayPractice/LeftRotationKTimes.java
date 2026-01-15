package arrayPractice;

public class LeftRotationKTimes {

	public static void main(String[] args) {
		int[] a= {11,2,12,3,4,4,7,8};
		int k=9;
		int n=a.length;
		k=k%n; //if k size is larger, to make it simpler we use this
		int temp[]=new int[k];
		for(int i=0;i<k;i++) {  //saving k size array into temp array
			temp[i]=a[i];
		}
		
		for(int i=k;i<n;i++) {  //shift array to left by k positions
			a[i-k]=a[i];
		}
		
		for(int i=n-k;i<n;i++) {  //adding temp array
			a[i]=temp[i-(n-k)];
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		
		}

	

}
