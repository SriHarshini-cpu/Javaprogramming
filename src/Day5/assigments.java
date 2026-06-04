package Day5;

public class assigments {

	public static void main(String[] args) {
		// Reverse a num 
		
		/*int num=1234;
		int rev=0;
		
		while(num!=0)
		{
			rev=rev*10 + num%10 ; // 0*10 + 1234%10 = 0+4 =4    40+3=43  430+2=432  4320+1=4321
			num=num/10; //1234/10 = 123  123/10=12 12/10=1 1/10=0
		}
		System.out.println("reverse number is " + rev);
		  
		if(rev==num)
		{
			System.out.println("num is palindrome");
		}
		else
		{
			System.out.println("num is not palindrome");
		}
		*/
		
		//count number of digits in number
		
		 /* int count = 0, num =123456;

		    while (num != 0) //123456
		    {
		      // num = num/10
		    	
		      num /= 10; //12345
		      ++count;
		    }
		    System.out.println("Number of digits:" + count);
		    */
		 
		// count of even and odd digits in a number
		 
		 /* int num=23456;
		int even_count=0;
		int odd_count=0;
		
		while(num>0) //23456  2345  234 23 2
		{
			 int rem=num%10; //6 5 4 3 2
			 {
				 if(rem%2==0)
				 {
					 even_count++; //1+1+1
				 }
				 else
				 {
					 odd_count++; //1+1
				 }
				 num=num/10; //2345 234 23 2
			 }
		}
		System.out.println("number of even digits :"   + even_count);
		System.out.println( "number of odd digits :"+ odd_count);
        */
		
		
		// count sum of digits
		
		int num = 12345;
		int sum =0;
		while(num>0)
		{
			sum = sum + num %10; // 0 + 5 = 5  +4=9 +3=12 +2=14 +1=15
			num=num/10; //1234 123 12 1
			
		}
		System.out.println("sum of digits:" + sum );
	}

}
