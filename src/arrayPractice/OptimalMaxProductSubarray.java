package arrayPractice;

public class OptimalMaxProductSubarray {

	public static void main(String[] args) {
		int a[]= {1, 2, -1, 2,-2, 0,99};
		int n=a.length;
		int max=a[0];
		int min=a[0];
		int result=a[0];
		
		for(int i=1;i<n;i++) {
			int current=a[i];
			if(current<0) { //swap max with min
				int temp=max;
				max=min;
				min=temp;
			}
			max=Math.max(current, current*max);
			min=Math.min(current, current*min);
		}
		result=Math.max(result, max);
		System.out.println(result);
	}

}
