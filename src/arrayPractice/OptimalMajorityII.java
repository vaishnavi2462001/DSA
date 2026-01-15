package arrayPractice;

public class OptimalMajorityII {

	public static void main(String[] args) {
		//follows same majorityy moore algo
		//instead we use 2 count values because the question says there are 2 majority elements
		//use i pointer , store initial element and make count 1
		//if beside element matches with stored value, then increment or else decrement
		
		int a[]= {1, 2, 1, 1, 1, 2, 1, 1, 2, 2, 2, 2};
		int n=a.length;
		int count=0;
		int ele=0;
		int count1=0;
		int ele1=0;
		for(int i=0;i<n;i++) {
			
			if(count==0 && a[i]!=ele1) {
				count =1;
				ele=a[i];
			}
			else if(count1==0 && a[i]!=ele) { //because we are assigning a[i] to ele1 , 
				                               //it should not be equal to ele
				count1 =1;
				ele1=a[i];
			}
			else if(a[i]==ele) {
				count++;
			}
			else if(a[i]==ele1) {
				count1++;
			}
			else {
				count--;
				count1--;
			}
		}
		
		int count2=0;
		int count3=0;
		for(int i=0;i<n;i++) {
			if(a[i]==ele) {
				count2++;
			}
			else if(a[i]==ele1) {
				count3++;
			}
		}
		if(count2>n/3) {
			System.out.println("the  majority element "+ ele);
		}
		if(count3>n/3) {
			System.out.println("the  majority element "+ ele1);
		}
		

	}

}
