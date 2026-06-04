package Day7;

import java.util.Scanner;

public class takingmultipleinputsfromkeyboard {

	public static void main(String[] args) {
		
		//example:1
		
	try (Scanner sc = new Scanner(System.in)) {
		System.out.println("enter your name");
		String name=sc.next();
		System.out.println("your name is:" + name);
		
		System.out.println("enter your age");
		int age=sc.nextInt();
		System.out.println("enter your age"+ age);
	}
		
		/*System.out.println("enter frst number");
		int num1=sc.nextInt();
		
		System.out.println("enter scnd number");
		int num2=sc.nextInt();
		
		System.out.println("addition of two num:" + (num1+num2));
		*/
		
		//Example:2


	}

}
