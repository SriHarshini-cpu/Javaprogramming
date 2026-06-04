package Day6;

public class objectarray {

	public static void main(String[] args) {
		// to store different data types
		
		Object a[]= {100,10.5,"hi",'a',true};
		
		// enhanced for loop
		
			/*for(Object x:a) {
				System.out.println(x);
			}
			*/
		// normal for loop
		
		for(int i=0;i<a.length-1;i++)
		{
			System.out.println(a[i]);
		}
		
		
	}

}
