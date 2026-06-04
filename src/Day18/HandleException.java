package Day18;

import java.util.Scanner;

public class HandleException {

	public static void main(String[] args) {
		
		
		
		
		   System.out.println("program is started ");
		   
		   try (Scanner sc = new Scanner(System.in)) {
			System.out.println("enter a num");
			   int num=sc.nextInt();
			   
			   
			   try 
			   {
			   System.out.println(100/num); //Arithmetic exception
			   }
			   catch(ArithmeticException e) 
			   {
				  System.out.println("invalid data"); 
			   }
		}
		   
		
		 //Example1
		   
		   System.out.println("program is completed ");
		   System.out.println("program is exited ");
		   
	}

}
