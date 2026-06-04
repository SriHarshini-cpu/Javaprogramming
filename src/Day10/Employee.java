package Day10;

public class Employee {
	
	
	int eid;
	String ename;
	String job;
	int sal;
	
	//methods
	
	void display()
	{
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(sal);
	}
	
	
	

	public static void main(String[] args) 
	{
		Employee emp1=new Employee(); //object 1
		emp1.eid=100;
		emp1.ename="john";
		emp1.job="manager";
		emp1.sal=10000;
		emp1.display();
		
		Employee emp2=new Employee(); //object 2
		emp2.eid=200;
		emp2.ename="mohn";
		emp2.job="sr.manager";
		emp2.sal=20000;
		emp2.display();
		
	
		
		
	}

}
