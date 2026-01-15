package arrayPractice;

public class OptimalMethodArrangingElementsBySign {

	public static void main(String[] args) {                 //ERROR
		int a[]= {1, -2, 2, 1, 2, -6, 8,-100, 1, 1};
		int res[]=new int[a.length];
		int posind=0;
		int negind=1;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>0) {
				if(posind<a.length) {
				res[posind]=a[i];
				posind=posind+2;
			}
			}
			else {
				if(negind<a.length) {
				res[negind]=a[i];
				negind=negind+2;
			}
			}
			
		}
//		int i=0;
//		while(posind<a.length && i<a.length) {
//			 if(res[i] == 0) {
//			res[i]=a[posind];
//			posind++;
//		}
//		i++;
//	}
		int i=0;
		while(posind<a.length) {
			res[i]=a[posind];
			posind++;
			i++;
		}
		
		int j=0;
		while(negind<a.length) {
			res[j]=a[negind];
			negind++;
			j++;
		}
		
//		int j=0;
//		while(negind<a.length && j<a.length) {
//			 if(res[j] == 0) {
//			res[j]=a[negind];
//			negind++;
//		}
//		j++;
//		}
		
		for(int k=0;k<res.length;k++) {
			System.out.print(res[k]+ " ");
		}
		
		

	}

}
