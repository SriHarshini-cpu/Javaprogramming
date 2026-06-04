package Day15;

public class Superkeyword
   {
	String color ="white";
	

void eat() {
	System.out.println("eating");
}
   }

class Dog extends Superkeyword
{
	String color="black";
	
	void displaycolor()
	{
		System.out.println(super.color);
	}
	
	void eat() {
		System.out.println("eating bread");
		
		super.eat();
	}
	
	
}
