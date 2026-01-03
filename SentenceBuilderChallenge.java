package Day1;

import java.util.Scanner;

public class SentenceBuilderChallenge {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner (System.in);
		
		String name;
		int age;
		double gpa;
		String bloodType;
		
		System.out.println("Enter name: ");
		name = scanner.next();
		
		System.out.println("Enter your age: ");
		age = scanner.nextInt();
		
		System.out.println("Enter your GPA: ");
		gpa = scanner.nextDouble();
		
		System.out.println("Enter your Blood type: ");
		bloodType = scanner.next();
				
		System.out.println("My name is " + name); 
		System.out.println("I am " + age + " years old");
		System.out.println("My GPA is " + gpa);
		System.out.println("My blood type is " + bloodType);
		
	}

}
