package Day18;

public class Exceptions {

	@SuppressWarnings("null")
	public static void main(String[] args) {
		
   System.out.println("program is started ");
   
   
   
   //Example1
   
/*   System.out.println("enter a num");
   int num=sc.nextInt();
   
   System.out.println(100/num); //Arithmetic exception
 */  
   
   //Example2
   
/*   int a[]=new int[5];
   
   System.out.println("enter position(0-4)");
   int pos=sc.nextInt();
   
   System.out.println("enter a value");
   int val=sc.nextInt();
   
   a[pos]=val; //ArrayIndexOutOfBoundsException
   
   System.out.println(a[pos]);
  */
   
   //Example3
   
/*   String s="welcome"; //NumberFormatException
   int num=Integer.parseInt(s);
   System.out.println(num);
*/
   
   //Example4
   
   String s=null;
   System.out.println(s.length());  //NullPointerException
   
   
   
   
   System.out.println("program is completed ");
   System.out.println("program is exited ");
   
	}

}
