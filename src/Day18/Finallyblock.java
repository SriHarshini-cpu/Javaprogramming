package Day18;

public class Finallyblock {

	public static void main(String[] args) {
		
		

		   System.out.println("program is started ");
		   
		   try 
		   {
		   String s="welcome";
		   System.out.println(s.length()); 
		   }
		
		 catch(Exception e) //parent class of all type of exception
		   {
			   System.out.println("catch block Handled exception");
			   System.out.println(e.getMessage());
		   }
		   finally 
		   {
			  System.out.println("you entered into finally block"); 
		   }
		    
		   System.out.println("program is completed ");
		   System.out.println("program is exited ");
		   
	}

}
