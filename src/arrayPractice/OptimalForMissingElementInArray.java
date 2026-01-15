package arrayPractice;

public class OptimalForMissingElementInArray {

	public static void main(String[] args) {
		int a[]= {1,2,4,6};
		int n=6;
		int s=(n*(n+1))/2;   //sum of n natural numbers
		int sum=0;
		
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];
		}
		
		System.out.println("the missing elements "+(s-sum));
	
	}

}
