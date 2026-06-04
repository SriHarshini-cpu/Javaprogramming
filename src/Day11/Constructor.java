package Day11;

public class Constructor {
	
	int x,y;
	
	Constructor () //default constructor
	{
		x=100;
		y=50;
	}
	

	Constructor (int a,int b) //parameterized constructor
	{
		x=a;
		y=b;
	}
	void sum() {
		System.out.println(x+y);
	}
	
	

	public static void main(String[] args) {
		 // Constructor c =new Constructor();//invoke default constructor
		
		Constructor c =new Constructor(30,40);
		c.sum();
		

	}

}
