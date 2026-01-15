package arrayPractice;

public class OptimalMajorityElementUsingMooreVoting {

	public static void main(String[] args) {
		int a[]= {1, 2, 1, 1,3, 1, 1, 2, 1, 2};
		int n=a.length;
		//in this algorithm, start with first element in array with i
		//take that element and increment count to 1 and move next
		//for next element if same first element not present then make the count 0
		//if same element we increment or else we decrement by 1
		//when reaches 0 , stop and we take next element as new element and take count and increment if same is present
		//or else we decrement by 1
		
		//step 2 verify from the array
		
		//this is called Moore's Voting algo
		
		int count=0;
		int ele = 0;
		for(int i=0;i<n;i++) {
			if(count==0) {
				count=1;
				ele=a[i];
			}
			else if(a[i]==ele) {
				count++;
			}
			else {
				count--;
			}
		}
		//verification by checking count of that particular element manually
		int count1=0;
		for(int i=0;i<n;i++) {
			if(a[i]==ele) {
				count1++;
			}
		}
		if(count1>n/2) {
			System.out.println("element is "+ele);
		}
		else {
			System.out.println("no majority element");
		}

	}

}
