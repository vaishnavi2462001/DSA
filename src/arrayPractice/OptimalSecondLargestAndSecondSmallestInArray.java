package arrayPractice;

import java.util.Scanner;

public class OptimalSecondLargestAndSecondSmallestInArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			a[i] = sc.nextInt();
		}
		// for second largest
		int max = a[0];
		int secondmax = -1;
		for (int i = 1; i < n; i++) {
			if (a[i] > max) {
				secondmax = max;
				max = a[i];
			} else if (a[i] < max && a[i] > secondmax) {
				secondmax = a[i];
			}
		}
		System.out.println("max - " + max);
		System.out.println("secondmax - " + secondmax);

		// for second smallest
		int min = a[0];
		int secondmin = Integer.MAX_VALUE;
		for (int i = 1; i < n; i++) {
			if (a[i] < min) {
				secondmin = min;
				min = a[i];
			} else if (a[i] > min && a[i] < secondmin) {
				secondmin = a[i];
			}
		}
		System.out.println("min - " + min);
		System.out.println("secondmin - " + secondmin);

	}

}
