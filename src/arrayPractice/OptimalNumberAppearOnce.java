package arrayPractice;

public class OptimalNumberAppearOnce {

	public static void main(String[] args) {
		int a[]= {1,1,2,2,3,4,4,5};
		int xor=0;
		for(int i=0;i<a.length;i++) {
			xor=xor^a[i];
		}
		System.out.println("the number appeared once - "+xor);

	}

}
