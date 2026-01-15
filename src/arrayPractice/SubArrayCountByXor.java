package arrayPractice;

public class SubArrayCountByXor {

	public static void main(String[] args) {
		int a[] = { 4, 2, 2, 6, 4, 1, -9 };
		int k = 6;
		int n = a.length;
		int count = 0;
		for (int i = 0; i < n; i++) {
			int xor = 0;

			for (int j = i; j < n; j++) {
				xor = xor ^ a[j];
				if (xor == k) {
					count++;

				}
			}
		}
		System.out.println(count);

	}

}
