package Day3;

public class swapping2variables {

	public static void main(String[] args) {
		// without using temp variable
		
		int a= 1 , b=2;
		System.out.println("before swapping, a ="+a +" and b="+b);
		
		//method 1
		
		a=a+b;
		b=a-b;
		a=a-b;
	
		//method 2
		
		//b= a+b- (a=b);
		
		System.out.println("after swapping, a ="+a +" and b="+b);
	}

}
