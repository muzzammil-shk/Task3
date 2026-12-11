package array;

import java.util.Scanner;

public class DivisibleBy3and5 {
	public void acceptValue(int []y) {
		
		Scanner sc = new Scanner(System.in);

		 int len = y.length;

	     System.out.println("Length of Array = " + len);
	     System.out.println("Enter Values in Array:- ");

	     for(int i = 0; i < len; i++) {
	         y[i] = sc.nextInt();
	     }
	 }
	
	public void displayValue(int []h) {
		int i = 0;
		boolean found = false;
		System.out.println("Number Divisible By 3 and 5:- ");
		while(i < h.length) {
			if(h[i] % 3 == 0 && h[i] % 5 == 0) {	
				System.out.println(h[i]);
				found = true;
			}
			i++;
		}
		if(found == false) {
			System.out.println("No Number in the array is divisible by 3 and 5");
		}
	}
}

