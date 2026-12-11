package array;

import java.util.Scanner;

public class ArraySum {
	 private static Scanner sc = new Scanner(System.in);

	 public void acceptValue(int []y) {

		 int len = y.length;

	     System.out.println("Length of Array = " + len);
	     System.out.println("Enter Values in Array:- ");

	     for(int i = 0; i < len; i++) {
	         y[i] = sc.nextInt();
	     }
	 }
	    
	 public int findSum(int h[]) {
		 int i = 0;
		 int sum = 0;
		 
		 while(i < h.length) {
			 sum = sum + h[i];
			 
			 i++;
		 }
		 
		 return sum;
	 }
}
