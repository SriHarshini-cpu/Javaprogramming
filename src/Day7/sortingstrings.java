package Day7;

import java.util.Arrays;

public class sortingstrings {

	public static void main(String[] args) {
		     
		
		//char s[]= {'D','B','A','C'};
		
		String s[]= {"John","Rohith","Apple","Zebra","Hello"};
		
		System.out.println("before sorting:" + Arrays.toString(s));
		
		Arrays.sort(s);
		
		System.out.println("after sorting:" + Arrays.toString(s));

	}

}
