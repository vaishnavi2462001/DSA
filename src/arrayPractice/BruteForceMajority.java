package arrayPractice;

public class BruteForceMajority {

	public static void main(String[] args) {
		int a[]= {2, 1, 2,1, 1};
		int n=a.length;
		int count;
		//elements appears more than n/2 times where n is size of the array
		for(int i=0;i<n;i++) {
			count=0;
			for(int j=0;j<n;j++) {
				if(a[i]==a[j]) {
					count++;
				}
					
			}
			if(count>n/2) {
				System.out.println("the majority element is "+a[i]);
				break;
			}
			
		}
		

	}

}
