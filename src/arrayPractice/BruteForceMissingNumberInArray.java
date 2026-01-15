package arrayPractice;

public class BruteForceMissingNumberInArray {

	public static void main(String[] args) {
		int a[]= {1,2,4,3};
		int n=6;
		
		for(int i=1;i<n;i++) {  //natural starts from 1
			int flag=0;
			for(int j=0;j<a.length-1;j++) { //iterate through entire array by taking second element
				if(a[j]==i) {
					flag=1;
					break;
				}
			}
		
		if(flag==0) {
			System.out.println("the missing element is "+i);
		}
		
		}
		
	}

}
