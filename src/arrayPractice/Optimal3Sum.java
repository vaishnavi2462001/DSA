package arrayPractice;
import java.util.*;
public class Optimal3Sum {

	public static void main(String[] args) {
		//sort array
		//put i=0, j=i+1, k=n-1;
		//run loop from i=0->n-2 where n-2 is the last ith position
		//i matches with i-1 then skip the process  
		//check i+j+k=sum then j++, k--
		//same add while condition j element matches with j-1 i.e prev element j++
		//but for k compare with k+1 because after one iteration k decrement so the current needs to
		//compare with right side
		//
		
		
		
		
		int a[]= {1, 2, 1,3, 0, 1, 8, 1, -4};
		int n=a.length;
		Arrays.sort(a);  //nlogn
		int sum=4;
		int count=0;
		for(int i=0;i<n-2;i++) {
			int j=i+1;
			int k=n-1;
			if(i>0 && a[i]==a[i-1]) continue;
			while(j<k) {
				if((a[i]+a[j]+a[k])==sum) {
					System.out.print(a[i]+" "+a[j]+" "+a[k]);
					System.out.println();		
					count++;
					j++;
					k--;
					while(j<k &&(a[j]==a[j-1])) {
						j++;
					}
					while(j<k && (a[k]==a[k+1])) {
						k--;
					}
				}
				else if((a[i]+a[j]+a[k])<sum) {
					j++;
				}
				else {
					k--;
				}
			}
		}
		System.out.println("number of possibilities"+count);
	}

}
