package arrayPractice;

public class OptimalLeadersInArray {

	public static void main(String[] args) {
		int a[]= {1, 2, -2, 99, 8,101,-9,88};
		//strt from end and keep i at end 
		//initially take max=min_value and compare with a[i], if greater than a[i] is leader and tnen i++
		//when leader elemenys found push it to the result array
		int res[]=new int[a.length];
		int start=0;
		int count=0;
		int max=Integer.MIN_VALUE;
		for(int i=a.length-1;i>=0;i--) {
			if(a[i]>max) {
				res[start]=a[i];
				start++;
				max=Math.max(max, a[i]);
				count++;
			}
		}
		for(int i=count-1;i>=0;i--) {
			System.out.print(res[i]+" ");
		}
	}

}
