package Day7;

import java.util.Arrays;
import java.util.Scanner;

public class readingandwritingdataintoarray {

	public static void main(String[] args) {
		
		int a[]=new int[3];
		
		try (Scanner sc = new Scanner(System.in)) {
			for( int i=0;i<a.length;i++)
			{
				System.out.println("enter a value");
				a[i]=sc.nextInt();
			}
		}
		
		System.out.println("printing array elements");
		System.out.print(Arrays.toString(a));
		
		
		
	}

}
