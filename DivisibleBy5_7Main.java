package array;

import java.util.Scanner;

public class DivisibleBy5_7Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size of Array:-");
        int n = sc.nextInt();

        int a[] = new int[n];

        DivisibleBy5_7 d = new DivisibleBy5_7();

        d.acceptValue(a);

        d.displayValue(a);
	}

}
