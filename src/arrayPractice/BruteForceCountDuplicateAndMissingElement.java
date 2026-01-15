package arrayPractice;

public class BruteForceCountDuplicateAndMissingElement {

	public static void main(String[] args) {
		int a[]= {1, 2, 0, 5, 2,1,7};
		int n=a.length;
		int missing=0;
		int duplicate=0;
		int duplicatecount=0;
		int missingcount=0;
		
		for(int i=1;i<n;i++) {
			int count=0;
			for(int j=0;j<n;j++) {
				if(a[j]==i) {
					count++;
				}
			}
				if(count>1) {
					duplicate=i;
					duplicatecount++;
				}
				else if(count==0) {
					missing=i;
					missingcount++;
				}
			
		}
		System.out.println("duplicatecount "+duplicatecount);
		System.out.println("missingcount "+missingcount);
		System.out.println("duplicate "+duplicate);
		System.out.println("missing "+missing);


	}

}
