package Day18;

public class HandlingExceptionsWithoutKnowingExceptiontype {

	@SuppressWarnings("null")
	public static void main(String[] args) {
		
		
		   System.out.println("program is started ");
		   
		   try 
		   {
		   String s=null;
		   System.out.println(s.length()); 
		   }
		   catch(Exception e) //parent class of all type of exception
		   {
			   System.out.println("Handled exception");
			   System.out.println(e.getMessage());
		   }
		    
		   System.out.println("program is completed ");
		   System.out.println("program is exited ");
		   
	}

}
