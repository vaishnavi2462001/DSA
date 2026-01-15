package arrayPractice;

public class OptimalMethodMoveZeroToEnd {
	
	public static void swap(int a[],int i, int j) {
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
	}

	public static void main(String[] args) {
		int a[]= {1,2,0,22,0,0,0,11};
		int n=a.length;
		
		//if any zero element approaches , swap with non zero element
		//set j position at first 0 element
		int j=-1;
		for(int i=0;i<n;i++) {
			if(a[i]==0) {
				j=i;     //got first 0 element index 
				break;
			}
		}
		
		if(j==-1) {  //j=-1 then there is no zero elements,so print a as it is
			for(int i=0;i<n;i++) {
				System.out.println(a[i]+" ");
			}
		}
		
		//if i is not zero then swap with j and move non zero to left side
		for(int i=j+1;i<n;i++) {
			if(a[i]!=0) {
				swap(a,i,j);
				j++;
			}
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}

	}

}
