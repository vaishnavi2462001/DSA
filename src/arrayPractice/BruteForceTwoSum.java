package arrayPractice;

public class BruteForceTwoSum {

	public static void main(String[] args) {
		// any 2 elements in array together as sum gives the k value
		int a[]= {1, 22, 1, 23, 23,1};
		int k=24;
		int n1=0,n2=0;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if((a[i]+a[j])==k) {
					n1=a[i];
					n2=a[j];
				}
			}
		}
        System.out.print("the elements are "+n1+","+n2);
	}

}
