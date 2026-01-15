package arrayPractice;

public class BruteForceMajorityIII {

	public static void main(String[] args) {
		int a[]= {1, 2, 3,1,1, 1, 9, 0,0, 0};          
		int n=a.length;
		for(int i=0;i<n;i++) {
			int count=0;
			for(int j=i;j<n;j++) {
				if(a[i]==a[j]) {
					count++;
				}
			}
			if(count==(n/3)) {
				System.out.println("the majority element is" +a[i]);
			}
		}

	}

}
