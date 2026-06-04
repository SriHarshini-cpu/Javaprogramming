package Day17;

public class Dataconversionmethods {

	public static void main(String[] args) {
		//1.String --> int
		
		//String s="welcome"; (cannot covert to int)
		
	/*	String s1 ="10";
		String s2="20";
		
		System.out.println(s1+s2); //1020
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2)); //30
		
	*/
		//2.String-->double
		
    /*     String s1="10.5";
		String s2="245.9";
		//Double.parseDouble(s1);
		//Double.parseDouble(s2);
		
		System.out.println(Double.parseDouble(s1)+Double.parseDouble(s2)); //256.4
		
		//3.String --> boolean 
		
		String s="false"; //other than true if u pass any string it wil return false
		System.out.println(Boolean.parseBoolean(s));  //false
	*/	
		
		// String --->char (not possible)
		
		// int ,double,char,boolean--->String
		
		int a=10;
		double d=10.9;
		char c ='a';
		boolean bool=true;
		
		System.out.println(String.valueOf(c));
		System.out.println(String.valueOf(a));
		System.out.println(String.valueOf(bool));
		System.out.println(String.valueOf(d));
		
	}

}
