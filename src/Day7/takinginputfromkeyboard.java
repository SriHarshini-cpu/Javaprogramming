package Day7;

import java.util.Scanner;

public class takinginputfromkeyboard {

	public static void main(String[] args) {
		// int num=20; // hard coded value
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("enter a number:");
			
			int num=sc.nextInt();
			
			System.out.println(num);
		}
		

	}

}
