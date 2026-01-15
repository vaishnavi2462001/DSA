package arrayPractice;
import java.util.*;

public class OptimalMergeOverlappingIntervals {

	public static void main(String[] args) {
		int a[][]= {{1,3},{2,6},{8,9},{6,10},{9,11},{15,18}};
		int n=a.length;
		Arrays.sort(a, Comparator.comparingInt(Interval->Interval[0]));
		List<List<Integer>>list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			if(list.isEmpty() || a[i][0]>list.get(list.size()-1).get(1)) {
				List<Integer>random=new ArrayList<>();
				random.add(a[i][0]);
				random.add(a[i][1]);
				list.add(random);
				
			}
			else {
				list.get(list.size()-1).set(1,Math.max(list.get(list.size()-1).get(1), a[i][1]));
			}
		}
		for(List<Integer> i:list) {
			System.out.print(i);
		}
		
		

	}

}
