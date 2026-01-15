package arrayPractice;

public class OptimalSortUsingDutchFlag {

	public static void main(String[] args) {
		int a[]= {1, 0, 1, 2, 0, 0, 1, 2,};
		int low=0;
		int mid=0;
		int high=a.length-1;
		while(mid<=high) {
			if(a[mid]==0) {  //if a[mid] is 0 swap with a[low]
				int temp=a[mid];
				a[mid]=a[low];
				a[low]=temp;
				low++;
				mid++;
				
			}
			else if(a[mid]==1) {
				mid++;
				
			}
			else { //swap with a[high]
				int temp=a[mid];
				a[mid]=a[high];
				a[high]=temp;
				high--;
				
			}
		}
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}

	}

}
