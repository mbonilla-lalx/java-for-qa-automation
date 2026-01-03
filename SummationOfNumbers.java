package Day4;

import java.util.Scanner;

public class SummationOfNumbers {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
	
		int numbers[] = new int[6];
		int x = 0;
		System.out.println("Enter 5 numbers to add");
		System.out.print("Number 1: ");
		numbers[0]= scan.nextInt();
		System.out.print("Number 2: ");
		numbers[1]= scan.nextInt();
		System.out.print("Number 3: ");
		numbers[2]= scan.nextInt();
		System.out.print("Number 4: ");
		numbers[3]= scan.nextInt();
		System.out.print("Number 5: ");
		numbers[4]= scan.nextInt();
		
		
		
		System.out.println("The tolal is "+ summation(numbers,x));
		
	}

	static int summation(int[] num1, int num2) {
		
		for(int i = 0; i < 5;i++) {
			num2 = num1[i] + num2;
		}
		return num2;
	}

}