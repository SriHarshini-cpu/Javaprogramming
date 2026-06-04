package Day3;

public class ternaryoperator {

	public static void main(String[] args) {
		
		// var = exp ? result1 :result2 ;
		
		
      //example 1
		
		/*int a=200,b=100;
		int x= (a>b) ? a : b;
		
		System.out.println(x);
		*/
		
		//example 2 
		
		int person_age = 30;
		String res = (person_age>=18)?"Eligible":"Not Eligible";
		System.out.println(res);
	}

}
