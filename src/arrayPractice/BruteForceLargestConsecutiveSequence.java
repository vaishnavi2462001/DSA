package arrayPractice;

public class BruteForceLargestConsecutiveSequence {

	public static void main(String[] args) {
		//take any elements in array and they should be shb seuest
		int a[]= {1, 11, 2, 22, 9, 7, 3, 33, 4};
		int res[]=new int[a.length];
		int start=0;
		int longest=1;
		int count;
		for(int i=0;i<a.length;i++) {
			count=1;
			int x=a[i];
			for(int j=i+1;j<a.length;j++) {
				if(a[j]==x+1) {
					count++;
					longest=Math.max(longest, count);
					x=a[j];
				}
			}
			
		}
		System.out.println(longest);

	}

}
