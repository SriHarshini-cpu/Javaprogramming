package Day19;



//upcasting-->coverting value from smaller to larger
// ex: int -->long

//downcasting-->coverting value from larger to smaller
// ex: long--->int

public class Typecasting {

	public static void main(String[] args) {
		
		
		//Upcasting--automatic(smaller to larger)
		
	/*	int intvalue=100;
		long longvalue=intvalue;
		System.out.println(longvalue);
     */
		
		//float floatvalue=10.5F;
		//double doublevalue=floatvalue;
		
		
		//downcating--manual(larger to smaller)
		
		//long longvalue=10000;
		//int intvalue=(int) longvalue;
		
		//double doublevalue=125.55;
		//float floatvalue=(float) doublevalue;
		
		// Example 1
		
	/*	int i =100;
		double d=i;  //upcasting
		System.out.println(d); //o/p:100.0
	*/
		
		// Example 2
		
		double d=10.5;
		int i=(int)d; //downcasting
		System.out.println(i); //o/p:10
		

	}

}
