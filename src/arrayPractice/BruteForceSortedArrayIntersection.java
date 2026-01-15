package arrayPractice;

public class BruteForceSortedArrayIntersection {

	public static void main(String[] args) {

		// check element wise in both arrays, if a and b has similar element stores in
		// new array

		int a[] = { 1, 11, 2, 22, 33, 33, 44 };
		int b[] = { 11, 22, 22, 33, 44 };
		int interaction[] = new int[a.length + b.length];
		int start = 0;
		int last;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < b.length; j++) {

				if (a[i] == b[j]) {
					if (start == 0) {
						last = Integer.MIN_VALUE; // means there is no last element
					} else {
						last = interaction[start - 1];
					}
					if (last != a[i]) {
						interaction[start] = a[i];
						start++;
					}
					break;
				}
			}
		}
		for (int i = 0; i < start; i++) {
			System.out.print(interaction[i] + " ");
		}

	}

}
