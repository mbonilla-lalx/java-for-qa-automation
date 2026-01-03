package Day2;

import java.util.Scanner;

public class AdditonFunctionCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		int x;
		int y;
		int z;
		
		System.out.print("Enter first number: ");
		x = scanner.nextInt();
		System.out.print("Enter second number: ");	
		y = scanner.nextInt();
		z = x + y;
		
		System.out.println("Result: " + x + " + " + y + " = " + z);
		
	}
	

}
