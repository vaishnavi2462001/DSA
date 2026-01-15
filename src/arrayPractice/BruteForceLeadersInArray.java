package arrayPractice;

public class BruteForceLeadersInArray {

	public static void main(String[] args) {
		int a[]= {1, 2, 11,12, 1, 0,-5};
		int count=0;
		
		for(int i=0;i<a.length;i++) {
			boolean flag=true;
			for(int j=i+1;j<a.length;j++) {
				if(a[j]>a[i]) {
					flag=false;
					break;
				}
			}
			if(flag==true) {
				count ++;
				System.out.println("leaders are "+a[i]);
			}
				
					
			}
		System.out.println("number of leaders are "+count);
		
		}

	}


