package array;

import java.util.Scanner;

public class DivisibleBy3and5Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size of Array:-");
        int n = sc.nextInt();

        int a[] = new int[n];

        DivisibleBy3and5 d = new DivisibleBy3and5();

        d.acceptValue(a);

        d.displayValue(a);
	}

}
