package arrayPractice;
import java.util.*;
public class BruteForce4Sum {

	public static void main(String[] args) {
		int a[]= {1, 2, 0, 1, 2, 3, 0, 0, 4, -1};
		//storing all possible i, j, k, l combinations in form of list using Arrays.asList
		//sort the list
		//add list to set which avoid repeated combinations and store unique combinations
		
		Set<List<Integer>>set=new HashSet<>();
		int target=3;
		int n=a.length;
		int count=0;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				for(int k=j+1;k<n;k++) {
					for(int l=k+1;l<n;l++) {
						if( (a[i]+a[j]+a[k]+a[l])==target){
							count++;
							List<Integer> r= Arrays.asList(a[i],a[j],a[k],a[l]);
							Collections.sort(r);
						    set.add(r);
						}
					}
				}
			}
		}
		
		System.out.println("count-"+set.size());
		for(List<Integer> i:set) {
			System.out.println(i);
		}
	}

}
