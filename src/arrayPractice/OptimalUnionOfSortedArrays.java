package arrayPractice;

public class OptimalUnionOfSortedArrays {

	public static void main(String[] args) {
		int a[] = { 1, 11, 22, 22, 33, 33, 55, 66 };
		int b[] = { 1, 1, 11, 44, 44, 55 };
		int union[] = new int[a.length + b.length];
		int start = 0;

		// take pointer i for array a
		// take pointer j for array b

		// compare i and j , which ever is small we will add in union
		// if i element got added then increment i, if j element added then increment
		// when comparing and select smallest number but upon checking it is already in
		// union then ignore and increment position
		// if any of the array reaches end and gets completed, then compare elements
		// present in the other array
		// check that left over elements in array with the union last added element, if
		// exists skip and move to other element and add directly

		int i = 0;
		int j = 0;
		int last;

		while (i < a.length && j < b.length) {
			if (start == 0) {
				last = Integer.MIN_VALUE; // because if start=0 then it means there is no assigned value
			} else {
				last = union[start - 1];
			}
			if (a[i] == b[j]) {
				if (a[i] != last) {
					union[start] = a[i];
					start++;
				}

				i++;
				j++;

			} else if (a[i] < b[j]) {
				if (a[i] != last) {
					union[start] = a[i];
					start++;
				}

				i++;

			} else if (b[j] < a[i]) {
				if (b[j] != last) {
					union[start] = b[j];
					start++;
				}

				j++;

			}
		}

		// if any elements left in a will be added to union array
		while (i < a.length) {
			if (start == 0) {
				last = Integer.MIN_VALUE; // because if start=0 then it means there is no assigned value
			} else {
				last = union[start - 1];
			}
			if (a[i] != last) {
				union[start] = a[i];
				start++;
			}

			i++;

		}

		// if any elements left in b will be added to union array
		while (j < b.length) {
			if (start == 0) {
				last = Integer.MIN_VALUE; // because if start=0 then it means there is no assigned value
			} else {
				last = union[start - 1];
			}
			if (b[j] != last) {
				union[start] = b[j];
				start++;
			}

			j++;

		}

		for (int k = 0; k < start; k++) {
			System.out.print(union[k] + " ");
		}

	}

}
