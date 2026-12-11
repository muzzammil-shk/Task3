package array;

import java.util.Scanner;

public class ArraySumMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size of Array:-");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		ArraySum s = new ArraySum();

        s.acceptValue(arr);
        
        int res = s.findSum(arr);
        
        System.out.println("Sum of Array:-"+res);
	}

}
