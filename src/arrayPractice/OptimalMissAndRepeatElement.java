package arrayPractice;

public class OptimalMissAndRepeatElement {

	public static void main(String[] args) {
		//a[i] is not in a[i]-1 position then swap or else i++
		//input values should be less or equal to length of array range
		int a[]= {1, 2, 5, 6, 2, 7, 1};
		int n=a.length;
		
		int miss=-1;
		int repeat=-1;
		int i=0;
		while(i<n) {
			if(a[i]>=1 && a[i]<=n && a[i]!=a[a[i]-1]) {
				int temp=a[i];
				a[i]=a[temp-1];
				a[temp-1]=temp;
			}
			else {
				i++;
			}
		}
		for(int j=0;j<n;j++) {
			if(a[j]!=j+1) {
				miss=j+1;
				repeat=a[j];
				System.out.println("missing - "+miss);
				System.out.println("repeat - "+repeat);
			}
		}
	
	}

}
