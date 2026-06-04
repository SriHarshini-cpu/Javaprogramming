package Day9;

public class StringvsStringBuffervsStringBuilder {

	public static void main(String[] args) {
		
		// String -->immutable
		
		/*String s="Sri";
		s.concat("Harshini");
		System.out.println(s); // Sri -->cannot change original value of s 
		*/
		
		
		// StringBuffer--->mutable
		
		/* StringBuffer s = new StringBuffer("Sri");
		s.append(" Harshini"); //   in stringBuffer append method lyk concat method
		System.out.println(s); //    Sri Harshini-->original value of s changed
		*/
		
		//StringBuilder--->mutable
		
		StringBuilder s = new StringBuilder("Sri");
		s.append(" Harshini"); //   in stringBuilder append method lyk concat method
		System.out.println(s); //   Sri Harshini-->original value of s changed
		
		
		
		
		
	}

}
