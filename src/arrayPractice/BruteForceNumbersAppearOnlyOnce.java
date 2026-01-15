package arrayPractice;

public class BruteForceNumbersAppearOnlyOnce {

	public static void main(String[] args) {
		//take one element from array and iterate from start to check occurances
		
		int a[]= {1,1,2,3,2,4,4};
		int n=a.length;
		
		for(int i=0;i<n;i++) {
			int num=a[i];
			int count=0;
			for(int j=0;j<n;j++) {
				if(a[j]==num) {
					count++;
				}
			}
			if(count==1) {
				System.out.println("appeared once - "+num);
			}
			
		}
		
		

	
	}
}


