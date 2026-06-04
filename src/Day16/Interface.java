package Day16;

interface Shape
{
	int len=10; //final & static
	int wid=20; //final & static
	
	void circle(); //abstract
	
	default void square()
	{
		System.out.println("this is default method");
	}
	
	static void rectangle(){
		System.out.println("this is static method");
	}
	
}




public class Interface implements Shape
{
	
	public void circle()
	{
		System.out.println("this is abstract method");
	}

	public static void main(String[] args) {
		
		// Scenarion 1
		/*Interface iobj=new Interface();
		iobj.circle();
		iobj.square();
		
		Shape.rectangle();  //static method can directly access from interface
		*/
		
		// Scenario 2
		Shape sh =new Interface();
		
		sh.circle();//abstract
		sh.square();//default
		
		Shape.rectangle();   //static method can directly access from interface
	}

}
