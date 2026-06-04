package Day13;

public class StaticKeyword {
	
	
	static int a=10; //static variable
	int b=20;        //non static varaible
	
	 static void m1()  //static method
	{
		System.out.println("this is static method");
	}
	 void m2()        //non-static method
	 {
		 System.out.println("this is non static method");
	 }
	void m()          //non static method
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}
	
	

	public static void main(String[] args)
	{
		
		//1. Static variables and static methods can be accessed directly without any object
		
		/*System.out.println(a);
		m1();
		*/
		
	//	System.out.println(b);//Non static variables and methods cannot be accessed
	//	m2();
		
		//2. Static methods cant access non-static stuff through object
		
		StaticKeyword sk=new StaticKeyword();
		/*System.out.println(sk.b);
		sk.m2();
		*/
		sk.m();

		
	}

}
