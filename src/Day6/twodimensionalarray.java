package Day6;

/*Declare an array
Add value in to array
Finding length of array
Read single and multiple values from array. 
*/

public class twodimensionalarray {

	public static void main(String[] args) {
		//declaring array
		
		//approach 1
		
		/*int a[][]=new int [3][2]; //int [rows] [coloumns]
		 a[0][0]=10;
		 a[0][1]=20;
		 a[1][0]=30;
		 a[1][1]=40;
		 a[2][0]=50;
		 a[2][1]=60;
		*/
		
		//approach 2
		
		int a[][] = { {10,20} ,{30,40},{50,60} };
		
		//find length of array
		
		System.out.println("length of rows"  + a.length);
		System.out.println("length of columns"  + a[1].length);
	   
		//Read single  value from array
		
		 // System.out.println(a[2][1]); //60
		
		//Read multiple values from array
		
		//normal loop
		
		/* for(int r=0;r<=2;r++)
		{
			for(int c=0;c<=1;c++)
			{
				System.out.print(a[r][c]+ " ");
			}
			    System.out.println();
		}
		*/
		
		
		//enhanced for loop
		
		 for(int arr[]:a)
		 {
			 for(int x:arr) {
				 System.out.print(x + " ");
			 }
			 System.out.println();
		 }
		
		
		
	
	}

}
