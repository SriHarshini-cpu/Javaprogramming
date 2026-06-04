package Day9;

import java.util.Arrays;

public class mutablevsimmutable {

	public static void main(String[] args) {
	 // mutable--->can change
      int a[]= {20,80,10,30};
      System.out.println(Arrays.toString(a));
      
      Arrays.sort(a); // mutable---> can change
     System.out.println(Arrays.toString(a));
     
     
     //immutable----> we cannot change
     String s=new String("welcome");
      String b=s.concat("to java");
     System.out.println(b);
	}

}
