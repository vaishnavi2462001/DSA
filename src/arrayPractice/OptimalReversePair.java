package arrayPractice;

public class OptimalReversePair {
	
	public static int pop(int a[], int l, int h) {
		if(l>=h) return 0; //if only one element
			int m=(l+h)/2;
			int c=0;
			c=c+pop(a, l,m);
			c=c+pop(a,m+1,h);
			c=c+countreverse(a,l,m,h);
			merge(a,l,m,h);	
		    return c;
	}
	

	private static void merge(int[] a, int l, int m, int h) {
		int left=l;
		int right=m+1;
		int n=a.length;
		int temp[]=new int[n];
		int start=0;
		while(left<=m && right<=h) {
			if(a[left]<=a[right]) {
				temp[start]=a[left];
				start++;
				left++;
			}
			else {
				temp[start]=a[right];
				start++;
				right++;
			}
		}
		while(left<=m) {
			temp[start]=a[left];
			start++;
			left++;
		}
		while(right<=h) {
			temp[start]=a[right];
			start++;
			right++;
		}
		
		//replace temp array with original
		for(int i=0;i<n;i++) {
			a[i]=temp[i];
		}
		
	}
	private static int countreverse(int a[], int l, int m, int h) {
		int count=0;
		int left=l;
		int right=m+1;
		while(left<=m && right<=h) {
			if(a[left]>2*a[right]) {
				right++;
			}
			count=count+right-(m+1);
		}
		return count;
		
	}


	public static void main(String[] args) {
		int a[]= {1, 2, 1, 11, 22, 11, 7, 9, 0};
		int n=a.length;
		pop(a,0,n-1);
		
		

	}

}
