package Day3;

public class Operators {

	public static void main(String[] args)

{
	// 1. Arithmetic operators + - * / %
		
		int a= 30, b=20;
		
		System.out.println("sum of a and b is:"+(a+b));
		System.out.println("Difference of a and b is:"+(a-b));
		System.out.println("Multiplication of a and b is:"+(a*b));
		System.out.println("Division of a and b is:"+(a/b));
		System.out.println("Modulous of a and b is:"+(a%b));
		
		
	// 2. Relational operators > >= < <= != ==
	// returns boolean 
		
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a!=b);
		System.out.println(a==b);
		
		
	// 3.Logical operators && || !
	// returns boolean 
		
		boolean x = true;
		boolean y = false;
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);
		
		boolean b1=10>20;
		System.out.println(b1);
		
	boolean b2=20>10;
	System.out.println(b2);
	
	System.out.println(b1&&b2);
	System.out.println(b1||b2);
	
		
	}
	

}
