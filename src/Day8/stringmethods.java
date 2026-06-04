package Day8;

import java.util.Arrays;

public class stringmethods {

	public static void main(String[] args) {
		/*String s = "welcome";
		String s=new String("welcome");
		
		System.out.println(s);
		*/
		
		// 1.length()---> length of string
         
		/*String s = "welcome";
		s.length();
		int l =s.length();
		//System.out.println(l); or System.out.println(s.length()) //7
	    */
		
		// 2. Concat()---->joining strings
		
		/*String s1="welcome";
		String s2=" to java";
		String s3 = "selenium";
		
		System.out.println(s1.concat(s2)); //welcome to java selenium
		
	
		//System.out.println(s1+s2+s3);
		System.out.println(s1.concat(s2).concat(s3));
		*/
		
		// 3. trim()--->remove spaces right and left
		
		/*String s ="   welcome   ";
		System.out.println(s.length()); 
		
           //  System.out.println(s);    print along with spaces
		System.out.println(s.trim());
		System.out.println(s.trim().length());
		*/
		
		// 4. charAt()---->returns a char in string , based on index
		
		/*String s="Harshini";
		System.out.println(s.charAt(3)); //s
		*/
		
		// 5. contains()----> returns true or false(checks string is part of main string or not)
		 
		/*String s="Thangeda";
		System.out.println(s.contains("Than")); //true
		System.out.println(s.contains("Geda")); //false
		System.out.println(s.contains("Thage")); //false
		*/
		
		// 6. equals()  , equalsIgnoreCase()---->compares strings
		
		/*String s1="Thangeda";
		String s2="Thangeda";
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals("than")); // false (case sensitive)
		System.out.println(s1.equalsIgnoreCase("than")); // true
		*/
		
		// 7. replace() ---->replace single / multiple (Sequence0 of characters in string
		
		/*String s = "welcome to java selenium python selenium";
		System.out.println(s.replace('e', 'z')); 
		
		System.out.println(s.replace("selenium", "playwright"));
		*/
		
		// 8. substring() ---->tries to extract substring from mainstring
		// starting index -->0
		// ending index---->1
		
		/*String s = "Selenium";
		System.out.println(s.substring(1,5)); // elen
		*/
		
		// 9. toUpperCase()  toLowerCase()
		
		String s= "Harshini";
		/*System.out.println(s.toUpperCase()); //HARSHINI
		System.out.println(s.toLowerCase()); //harshini
		*/
		
		// 10.split()---->split the string into multiple parts based on delimeter
		
		s = "abdc@gmail.com";
		
		// System.out.println(s.split("@")); (cant do this)
		
		String a[]=s.split("@"); //abdc 
		System.out.println(Arrays.toString(s.split("@"))); //[addc,gmail.com]
		System.out.println(a[0]); //abdc
		System.out.println(a[1]); //gmail.com
		
		// example1
		String amount= "$15,20,5"; //o/p:15205
		System.out.println(amount.replace("$", "").replace(",", "")); //15205
		
		// example2
		 s="abc,123@xyz"; //o/p : abc 123 xyz
		 String arr1[]=s.split(",");
		 System.out.println(Arrays.toString(arr1)); //[abc,123@xyz]
		 
		 String arr2[]=arr1[1].split("@");
		 System.out.println(Arrays.toString(arr2)); //[123,xyz]
		 
		 System.out.println(arr1[0]);
		 System.out.println(arr2[0]);
		 System.out.println(arr2[1]);
		 
	   // example3
		 s="abc 345";
		 String ar[]=s.split(" ");
		 System.out.println(Arrays.toString(ar)); //[abc,345]
		 
	// * % ^ & ( ) - ----> cant use as delimeters
		 
		
		
	
	
	}
	

}
