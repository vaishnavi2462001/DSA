package arrayPractice;
import java.util.*;
import java.util.Scanner;

public class Secondlargest {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
//		for(int i=0;i<n;i++) {
//			System.out.println(a[i]);
//		}
		int max=a[0];
		for(int i=1;i<n;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			
		}
		System.out.println("maximum "+max);
		int secondmax=-1; //if no second largest there then -1
		for(int i=0;i<n;i++) {
			if(a[i]>secondmax && a[i]!=max) {
				secondmax=a[i];
			}
		}
		System.out.println(" second maximum "+secondmax);
		
	}
//if array has -ve numbers then take secondmax as INTEGER.MIN
}
