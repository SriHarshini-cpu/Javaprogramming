package Day14;


class Parent
{
	void dispaly(int a)
	{
		System.out.println(a);
	}
}

class Child1 extends Parent
{
	void show(int b)
	{
		System.out.println(b);
	}
}

class Child2 extends Parent
{
	void print(int c)
	{
		System.out.println(c);
	}
}

public class Hierarchyinheritence {

	public static void main(String[] args)
	{
		Child1 c1=new Child1();
		
		c1.dispaly(100);
		c1.show(200);
		
		Child2 c2=new Child2();
		
		c2.dispaly(1000);
		c2.print(2000);
		
		
	}

}
