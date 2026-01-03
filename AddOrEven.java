package Day2;

import java.util.Scanner;

public class AddOrEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num;
	
		
		System.out.print("Enter a number: ");
		num = scan.nextInt();
		
		System.out.println();
		
		if(num%2==0){
			System.out.println("Even");
		}else if (num%2==1){
			System.out.println("Odd");
		}else {
			System.out.println("Invalid");
		}

	}

}
