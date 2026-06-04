package Day13;

public class thisKeyword {
	
	
	int x,y; //class variables/instance variables
	
	
	/*thisKeyword(int x,int y) // constructor
	{
		this.x=x;
		this.y=y;
	}
	*/
	
	
	void Setdata(int x, int y)
	{
		this.x=x;
		this.y=y;
	}
	
	
	void display() {
		System.out.println(x);
		System.out.println(y);
	}
	
	

	public static void main(String[] args) {
		
		thisKeyword th=new thisKeyword();
		
		//this_keyword th=new this_keyword();
		th.Setdata(100,200);
		th.display();
		
		

	}

}
