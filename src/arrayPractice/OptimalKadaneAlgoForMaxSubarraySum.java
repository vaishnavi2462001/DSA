package arrayPractice;

public class OptimalKadaneAlgoForMaxSubarraySum {

	public static void main(String[] args) {
		int a[] = { 1, 11, 2, 1, 11, 22, 33 };
		int max = Integer.MIN_VALUE;
		int start = 0;
		int ansstart = -1;
		int ansend = -1;
		int sum = 0;

		for (int i = 0; i < a.length; i++) {

			sum = sum + a[i];

			if (sum > max) {
				max = sum;
				ansstart = start;
				ansend = i;
			}

			if (sum < 0) {
				sum = 0;
				start = i + 1;
			}
		}
		System.out.println(max);
		for (int i = ansstart; i < ansend; i++) {
			System.out.print(a[i] + " ");
		}

	}

}
