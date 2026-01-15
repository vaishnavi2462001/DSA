package arrayPractice;

public class BrurteForceMaximumSubarraySum {

	public static void main(String[] args) {
		int a[]= {1, 11, 2,11, 111, 22, 33};
		int max=Integer.MIN_VALUE;
		//start from first element and check all the possibilities sub arrays till the end
		//like 1 and 1,11 and 1,11,2 - this way take every possible subarray till end and add everytime from start to end pointer
		//every time you move j add to sum value
		
		for(int i=0;i<a.length;i++) {
			int sum=0;
			for(int j=i;j<a.length;j++) { //for each element we iterate throughout the array
				sum=sum+a[j];
				max=Math.max(max, sum);
			}
			
		}
		System.out.println(max);
        
	}

}
