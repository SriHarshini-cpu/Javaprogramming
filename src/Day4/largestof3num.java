package Day4;

public class largestof3num {

	public static void main(String[] args) {
		
      /*
        a>b and a>c ——>a is largest
        b>a and b>c——>b is largest
        c>a and c>b——>c is largest
      */

		/*int a=10,b=200,c=30;
		
		if(a>b&&a>c)
		{
			System.out.println("a is largest");
		}
		else if(b>a&&b>c)
		{
			System.out.println("b is largest");
		}
		else 
		{
			System.out.println("c is largest");
		}
		*/
		int a=10 , b=20;
		
		String res= a>b?"a is greater":"b is greater";
		
		System.out.println(res);
	}
	

}
