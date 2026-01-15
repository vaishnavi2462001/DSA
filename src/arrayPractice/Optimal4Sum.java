package arrayPractice;

import java.util.Arrays;

public class Optimal4Sum {

	public static void main(String[] args) {
		int a[]= {1, 2, 1, 3,0,8,-4, 8, 0};
		Arrays.sort(a);
		int target=4;
		int n=a.length;
		for(int i=0;i<n-3;i++) {
			if(i>0 && a[i]==a[i-1]) continue;
			for(int j=i+1;j<n-2;j++) {
				if(j>i+1 && a[j]==a[j-1]) continue;
				int k=j+1;
				int l=n-1;
				while(k<l) {
					if((a[i]+a[j]+a[k]+a[l])==target){
						System.out.print(a[i]+" "+a[j]+" "+a[k]+" "+a[l]);
						System.out.println();
						k++;
						l--;
						while(k<l && a[k]==a[k-1]) k++;
						while(k<l && a[l]==a[l+1]) l--;
					}
					else if((a[i]+a[j]+a[k]+a[l])<target) {
						k++;
					}
					else {
						l--;
					}
				}
			}
		}
	}

}
