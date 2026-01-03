package Day3;

import java.util.Scanner;
import java.util.Random;

public class GuesTheNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		Random rand = new Random();

		int randomNum =rand.nextInt(100)+1;
		int i = 5;
		
		while(i > 0) {
			System.out.print("Gues the number between 1-100: ");
			int num = scan.nextInt();
			if(randomNum==num) {
				System.out.println("You got the correct number " + num +" ! ");
				break;
			}else if(randomNum > num){
				System.out.println("The number is higher.");
				System.out.println("Try again!");
				i--;
				System.out.println("You have " + i + " remaining live(s)!");
			}else if(randomNum < num){
				System.out.println("The number is lower.");
				System.out.println("Try again!");
				i--;
				System.out.println("You have " + i + " remaining live(s)!");
			}
				else {
					System.out.println("Invalid number try again!");
				}
			}
		System.out.println("Good game!");
		System.out.println("The number is " + randomNum);
		}

	}


