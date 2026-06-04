package Day6;

/* Declare an array
Add value in to array
Finding length of array
Read single and multiple values from array. 
*/


public class singledimensionalarray {

	public static void main(String[] args) {
		//approach 1
		
		/*int a[]=new int [5]; //declaring
		
		a[0]=10;  //assigning values to array
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		*/
		
		//approach 2
		
		int a[]= {10,20,30,40,50}; //declaring and assigning
	   
		//find length of an array
		
		System.out.println(a.length); // a.length we should use to find length
		
	    // read single value from array
		
		//System.out.println(a[4]); //4 is index
	
	   // read all values from array
		  // normal for loop
		
		/*for(int i=0;i<=a.length-1;i++)
		 {
			 System.out.println(a[i]);
		 }
		 */
		
		
		//enhanced for loop
		for(int x:a)
		{
			System.out.println(x);
		}
		
	}
	
	
	
	
	
	

}
