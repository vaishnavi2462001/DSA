package arrayPractice;

public class BruteForceRearrangeByElementsSigns {

	public static void main(String[] args) {
		// that means + - + - combination
		int a[] = { 1, 2, -1, -2, 3, 0, -100, 11, 2, -3 };
		int n = a.length;
		int positive[] = new int[n];
		int negative[] = new int[n];
		int posindex = 0;
		int negindex = 0;
		for (int i = 0; i < n; i++) {                  //negative numbers move to neg array so as positive
			if (a[i] > 0) {
				positive[posindex] = a[i];
				posindex++;
			}
			if (a[i] < 0) {
				negative[negindex] = a[i];
				negindex++;
			}
		}

		int p = 0;
		int q = 0;
		for (int i = 0; i < n; i++) {                  //arranging +ve at even position
			if (i % 2 == 0) {
				a[i] = positive[p];                    //arranging -ve at odd numbers
				p++;
			} else {
				a[i] = negative[q];
				q++;
			}
		}

		for (int i = 0; i < n; i++) {
			System.out.print(a[i] + " ");
		}

	}

}
