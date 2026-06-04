package Day19;

class Parent
{
	String name="john";
	
void m1()
{
	System.out.println("this is m1 method");
}
}

class Child extends Parent
{
	int id=100;
	void m2()
	{
		System.out.println("this is m2 method");
	}
}


public class Typecastingobjects1 {

	public static void main(String[] args) {
		
	/*	Child c=new Child();
		System.out.println(c.name); //parent
		c.m1();  //parent
		System.out.println(c.id);   //child
		c.m2();  //child
	*/
		
	/*	Parent p=new Child(); //upcasting
		System.out.println(p.name); //parent-->can access
		p.m1();  //parent-->can access
		
		
		
		//System.out.println(p.id);   //child-->we cannot access
		//p.m2();  //child---->we cannot access
	*/
		
		

	}

}
