package Day9;

public class reversestring {

	public static void main(String[] args) {
		
		// Apporach 1 -->length() , charAt()
		
		String s="Harshini";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
			
		}
		System.out.println("reverse string is:"+ rev);
		
		
		//Approach 2 --->without using any string methods
		
		String h="welcome";
		String reverse="";
		char a[]=h.toCharArray();
		
		for(int i=a.length-1;i>=0;i--) {
			reverse=reverse+a[i];
			
		}
		System.out.println("reverse string is:" + reverse);
		
		
		
		// Approach 3 ----> using stringbuffer class
		
		StringBuffer s1 = new StringBuffer("welcome");
		System.out.println(s1);
		System.out.println("Reverse string:"+s1.reverse());
		
		// Approach 4 ----> using stringbuilder class
		
		
		System.out.println(s1);
		System.out.println("Reverse string:"+s1.reverse());
		
		

	}

}
